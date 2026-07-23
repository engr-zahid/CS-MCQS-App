"""
Prepares the MCQ SQLite databases for bundling as Android app assets.

For each subject:
  - reads the raw scraped DS_DB table (col_1..col_9) from its one source file
  - cleans whitespace / HTML entities in text fields
  - drops rows whose stated answer doesn't match any of the 4 options (unusable - we
    can't tell which option is correct)
  - keeps every other row, including duplicate questions, and reuses each source row's
    original col_1 as the output `id` unchanged, so id ranges from the source database
    map 1:1 onto the bundled database (needed for topic-range definitions later)
  - writes a clean `questions` table (id, question, option_a..d, correct_index, explanation)
    into app/src/main/assets/databases/<slug>.sqlite

Run: python scripts/prepare_assets.py
"""
import html
import re
import sqlite3
from dataclasses import dataclass
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC_DIR = ROOT / "Databases"
OUT_DIR = ROOT / "app" / "src" / "main" / "assets" / "databases"

WS_RE = re.compile(r"\s+")
WHOLE_FLOAT_RE = re.compile(r"^-?\d+\.0$")


def clean_text(s):
    if s is None:
        return ""
    s = html.unescape(str(s))
    s = s.replace(" ", " ")
    s = WS_RE.sub(" ", s).strip()
    # The scraper round-tripped some numeric answers through pandas floats
    # (e.g. "11" -> "11.0"); strip the spurious ".0" when the whole field is one.
    if WHOLE_FLOAT_RE.match(s):
        s = s[:-2]
    return s


@dataclass
class Subject:
    slug: str
    name: str
    emoji: str
    color: str
    source: str


# Ordered basics -> advanced; this list order is the app's display order (see
# SubjectCatalog.loadAll on the Kotlin side, which preserves manifest line order).
SUBJECTS = [
    # Fundamentals / office / general IT
    Subject("computer_fundamentals", "Computer Fundamentals", "\U0001F4BB", "#42A5F5", "computerfundamentals_WithExplanations_14122023.sqlite"),
    Subject("computer_fundamentals_pak", "Computer Fundamentals (Pak MCQs)", "\U0001F4BB", "#5C9CE6", "computerfundamentals_pakmcqstest_28022024.sqlite"),
    Subject("ict", "ICT", "\U0001F4E1", "#26C6DA", "ict_withExplanations_19122023.sqlite"),
    Subject("it_knowledge", "IT Knowledge", "\U0001F4A1", "#FFCA28", "ITKnowledge_MCQsMate_UPSC_ImportantCompMCQs_WithExplanations_11032024.sqlite"),
    Subject("ms_office", "MS Office", "\U0001F4C4", "#42A5F5", "MSOffice_WithExplanations_21122023.sqlite"),
    # Programming
    Subject("html", "HTML", "\U0001F310", "#FF7043", "HTML_WithExplanations_19122023.sqlite"),
    Subject("cpp", "C++ Programming", "➕", "#5C6BC0", "cplusplus_WithExplanations_11032024.sqlite"),
    Subject("java", "Java Programming", "☕", "#FF7043", "java_WitheExplanations_19122023.sqlite"),
    Subject("oop", "Object Oriented Programming", "\U0001F9E9", "#AB47BC", "OOP_WithExplanations_11032024.sqlite"),
    # Core CS
    Subject("data_structures", "Data Structures", "\U0001F333", "#66BB6A", "dataStructures_WithExplanations_15122023.sqlite"),
    Subject("dld", "Digital Logic Design", "\U0001F50C", "#FFA726", "DLD_DB_MCQs.sqlite"),
    Subject("coa", "Computer Organization & Architecture", "\U0001F5A5️", "#5C6BC0", "coa_withExplanations_19122023.sqlite"),
    Subject("os", "Operating Systems", "\U0001F4BE", "#26A69A", "OS_WithExplanations_15122023.sqlite"),
    Subject("os_architecture", "OS Architecture", "\U0001F3D7️", "#8D6E63", "OSArchitecture_WithExplanations_22122023.sqlite"),
    Subject("dbms", "Database Management Systems", "\U0001F5C4️", "#26A69A", "dbms_withExplanations_19122023.sqlite"),
    # Hardware / embedded
    Subject("microprocessors", "Microprocessors", "\U0001F9EE", "#5C6BC0", "MICROPROCESSORS_DB_MCQs.sqlite"),
    Subject("embedded_systems", "Embedded Systems", "\U0001F527", "#8D6E63", "embeddedsystems_withExplanations_19122023.sqlite"),
    # Networking / security / cloud
    Subject("networking", "Networking & Data Communication", "\U0001F4E1", "#29B6F6", "NetworkingDataCom_WithExplanations_15122023.sqlite"),
    Subject("network_security", "Network Security", "\U0001F6E1️", "#EF5350", "networkSecurity_withExplanations_19122023.sqlite"),
    Subject("cyber_security", "Cyber Security", "\U0001F512", "#EF5350", "cybersecurity_withExplanations_19122023.sqlite"),
    Subject("cloud_computing", "Cloud Computing", "☁️", "#29B6F6", "cloudcomputing_withExplanations_19122023.sqlite"),
    Subject("iot", "Internet of Things", "\U0001F4F6", "#66BB6A", "IOT_withExplanations_19122023.sqlite"),
    # Software engineering / theory / advanced
    Subject("software_engineering", "Software Engineering", "\U0001F3E2", "#5C6BC0", "se_withExplanations_19122023.sqlite"),
    Subject("toc", "Theory of Computation", "\U0001F501", "#26A69A", "TOC_DB_MCQs.sqlite"),
    Subject("compiler_design", "Compiler Design", "⚙️", "#8D6E63", "COMPILERDESIGN_DB.sqlite"),
    Subject("ai", "Artificial Intelligence", "\U0001F916", "#7C4DFF", "ai_withExplanations_19122023.sqlite"),
    Subject("cs_general", "Computer Science (General)", "\U0001F393", "#42A5F5", "computerscienceandengineering_withexplanations_mcqsmate.sqlite"),
]


def read_rows(path: Path):
    con = sqlite3.connect(str(path))
    cur = con.cursor()
    cur.execute("SELECT col_1, col_2, col_3, col_4, col_5, col_6, col_7, col_8 FROM DS_DB ORDER BY col_1")
    rows = cur.fetchall()
    con.close()
    return rows


def build_subject(subject: Subject):
    clean_rows = []
    dropped_no_match = 0
    seen_ids = set()

    src_path = SRC_DIR / subject.source
    for source_id, q, a, b, c, d, ans, expl in read_rows(src_path):
        source_id = int(source_id)
        q = clean_text(q)
        options = [clean_text(a), clean_text(b), clean_text(c), clean_text(d)]
        ans = clean_text(ans)
        expl = clean_text(expl)

        if not q or any(o == "" for o in options):
            dropped_no_match += 1
            continue

        try:
            correct_index = options.index(ans)
        except ValueError:
            dropped_no_match += 1
            continue

        assert source_id not in seen_ids, f"duplicate source id {source_id} in {subject.source}"
        seen_ids.add(source_id)

        clean_rows.append((source_id, q, options[0], options[1], options[2], options[3], correct_index, expl))

    out_path = OUT_DIR / f"{subject.slug}.sqlite"
    if out_path.exists():
        out_path.unlink()

    con = sqlite3.connect(str(out_path))
    cur = con.cursor()
    cur.execute("""
        CREATE TABLE questions (
            id INTEGER PRIMARY KEY,
            question TEXT NOT NULL,
            option_a TEXT NOT NULL,
            option_b TEXT NOT NULL,
            option_c TEXT NOT NULL,
            option_d TEXT NOT NULL,
            correct_index INTEGER NOT NULL,
            explanation TEXT NOT NULL
        )
    """)
    cur.executemany(
        "INSERT INTO questions (id, question, option_a, option_b, option_c, option_d, correct_index, explanation) "
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
        clean_rows,
    )
    con.commit()
    con.execute("VACUUM")
    con.close()

    return len(clean_rows), dropped_no_match


def main():
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    manifest_lines = []
    total = 0
    print(f"{'slug':<28}{'name':<36}{'kept':>7}{'dropped':>9}")
    for subject in SUBJECTS:
        kept, dropped = build_subject(subject)
        total += kept
        print(f"{subject.slug:<28}{subject.name:<36}{kept:>7}{dropped:>9}")
        manifest_lines.append(f"{subject.slug}|{subject.name}|{subject.emoji}|{subject.color}|{kept}")
    print(f"\nTOTAL questions kept: {total}")

    manifest_path = OUT_DIR.parent / "subjects_manifest.txt"
    manifest_path.write_text("\n".join(manifest_lines), encoding="utf-8")
    print(f"Wrote manifest: {manifest_path}")


if __name__ == "__main__":
    main()
