"""
Extracts topic definitions (name + source-id range) from the user's legacy Android
app source (scripts/legacy_topics/{arrays.xml, MainActivity.java, MainActivity_extra.java})
and writes a `topics` table into each matching subject's bundled sqlite so the app can
offer a subject -> topic -> questions drill-down.

Run: python scripts/build_topics.py
"""
import html
import re
import sqlite3
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
LEGACY_DIR = ROOT / "scripts" / "legacy_topics"
DB_DIR = ROOT / "app" / "src" / "main" / "assets" / "databases"

# CASE_VALUE (legacy app) -> our subject slug. Cases with no matching subject/topic-name
# array (15 = microprocessors has no array in the provided arrays.xml; 25 = biotechnology
# has no matching subject) are intentionally omitted.
CASE_TO_SLUG = {
    "1": "computer_fundamentals",
    "2": "networking",
    "3": "os",
    "4": "data_structures",
    "5": "cpp",
    "6": "software_engineering",
    "7": "oop",
    "8": "java",
    "9": "dbms",
    "10": "coa",
    "11": "dld",
    "12": "cyber_security",
    "13": "ai",
    "14": "html",
    "16": "embedded_systems",
    "17": "toc",
    "18": "iot",
    "19": "network_security",
    "20": "cloud_computing",
    "23": "compiler_design",
    "304": "ict",
    "305": "ms_office",
    "306": "os_architecture",
    "307": "computer_fundamentals_pak",
    "308": "it_knowledge",
    "309": "cs_general",
}

WS_RE = re.compile(r"\s+")

# Manual corrections for transcription bugs in the *original* legacy app's source
# (e.g. oop case index 21 starts at "448" which overlaps the prior topic's 397-487
# range and is almost certainly a "488" typo).
RANGE_OVERRIDES: dict[tuple[str, int], tuple[int, int]] = {
    ("7", 21): (488, 611),
}


def clean_topic_name(s: str) -> str:
    s = html.unescape(s)
    s = s.replace("Â", "")  # stray mis-decoded non-breaking-space artifact ("Â ")
    s = WS_RE.sub(" ", s).strip()
    return s


def parse_arrays_xml(path: Path) -> dict[str, list[str]]:
    text = path.read_text(encoding="utf-8")
    arrays = {}
    for m in re.finditer(r'<array name="([^"]+)">(.*?)</array>', text, re.DOTALL):
        name, body = m.group(1), m.group(2)
        items = [clean_topic_name(x) for x in re.findall(r"<item>(.*?)</item>", body, re.DOTALL)]
        arrays[name] = items
    return arrays


def parse_case_to_array(java_text: str) -> dict[str, str]:
    """Outer switch: case "X": this.topics = ...R.array.NAME); break;"""
    mapping = {}
    for m in re.finditer(r'case "(\w+)":\s*this\.topics = getResources\(\)\.getStringArray\(R\.array\.(\w+)\);', java_text):
        mapping[m.group(1)] = m.group(2)
    return mapping


def parse_case_ranges(java_text: str) -> dict[str, dict[int, tuple[int, int]]]:
    """
    Inner (onItemClick) switch: for each outer `case "X":` block, extract either
    `case N: START="a"; END="b";` sub-switch entries, or the `if (idx==N) {START=a;END=b}`
    else-if chains used for a few small cases.
    """
    result: dict[str, dict[int, tuple[int, int]]] = {}

    # Split on top-level `case "X":` boundaries within the onItemClick switch region.
    case_starts = list(re.finditer(r'case "(\w+)":\s*\n\s*(?:switch|int iIndexOf)', java_text))
    for i, m in enumerate(case_starts):
        case_value = m.group(1)
        block_start = m.end()
        block_end = case_starts[i + 1].start() if i + 1 < len(case_starts) else len(java_text)
        block = java_text[block_start:block_end]

        ranges: dict[int, tuple[int, int]] = {}

        # Form A: `case N:\n ... START = "a";\n ... END = "b";`
        for cm in re.finditer(
            r"case (\d+):\s*"
            r'(?:MainActivity\.this\.START = "(\d+)";\s*'
            r'MainActivity\.this\.END = "(\d+)";)?',
            block,
        ):
            idx = int(cm.group(1))
            if cm.group(2) is not None:
                ranges[idx] = (int(cm.group(2)), int(cm.group(3)))

        # Form B: `if (iIndexOfN == K) { START = "a"; END = "b"; }` else-if chains
        for cm in re.finditer(
            r"(?:if|else if) \(iIndexOf\w* == (\d+)\) \{\s*"
            r'MainActivity\.this\.START = "(\d+)";\s*'
            r'MainActivity\.this\.END = "(\d+)";',
            block,
        ):
            idx = int(cm.group(1))
            ranges[idx] = (int(cm.group(2)), int(cm.group(3)))

        if ranges:
            result[case_value] = ranges

    return result


def get_max_id(slug: str) -> int:
    con = sqlite3.connect(str(DB_DIR / f"{slug}.sqlite"))
    row = con.execute("SELECT MAX(id) FROM questions").fetchone()
    con.close()
    return row[0] or 0


def write_topics_table(slug: str, topics: list[tuple[str, int, int]]) -> None:
    con = sqlite3.connect(str(DB_DIR / f"{slug}.sqlite"))
    cur = con.cursor()
    cur.execute("DROP TABLE IF EXISTS topics")
    cur.execute(
        """
        CREATE TABLE topics (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            start_id INTEGER NOT NULL,
            end_id INTEGER NOT NULL,
            sort_order INTEGER NOT NULL
        )
        """
    )
    cur.executemany(
        "INSERT INTO topics (name, start_id, end_id, sort_order) VALUES (?, ?, ?, ?)",
        [(name, start, end, order) for order, (name, start, end) in enumerate(topics)],
    )
    con.commit()
    con.execute("VACUUM")
    con.close()


def main():
    arrays = parse_arrays_xml(LEGACY_DIR / "arrays.xml")
    java_text = (LEGACY_DIR / "MainActivity.java").read_text(encoding="utf-8")
    java_text += "\n" + (LEGACY_DIR / "MainActivity_extra.java").read_text(encoding="utf-8")

    case_to_array = parse_case_to_array(java_text)
    case_ranges = parse_case_ranges(java_text)

    print(f"{'slug':<28}{'topics':>7}{'covered':>10}{'total':>8}{'coverage':>10}")
    for case_value, slug in CASE_TO_SLUG.items():
        array_name = case_to_array.get(case_value)
        names = arrays.get(array_name) if array_name else None
        ranges = case_ranges.get(case_value)

        if not names or not ranges:
            print(f"{slug:<28} SKIPPED (missing names or ranges for case {case_value})")
            continue

        for (ov_case, ov_idx), ov_range in RANGE_OVERRIDES.items():
            if ov_case == case_value and ov_idx in ranges:
                ranges[ov_idx] = ov_range

        max_id = get_max_id(slug)
        topics: list[tuple[str, int, int]] = []
        for idx in sorted(ranges):
            if idx >= len(names):
                continue
            start, end = ranges[idx]
            end = min(end, max_id)
            if start > max_id or start > end:
                continue
            topics.append((names[idx], start, end))

        covered = sum(e - s + 1 for _, s, e in topics)
        if topics and topics[-1][2] < max_id:
            topics.append(("Additional Questions", topics[-1][2] + 1, max_id))
            covered = max_id

        write_topics_table(slug, topics)
        coverage = f"{covered / max_id * 100:.0f}%" if max_id else "n/a"
        print(f"{slug:<28}{len(topics):>7}{covered:>10}{max_id:>8}{coverage:>10}")


if __name__ == "__main__":
    main()
