"""
Synthesizes short UI sound effects (correct / incorrect / lesson-complete / tap) as
16-bit PCM mono WAV files, written straight into the Android raw resources folder.

Goes for a bright, bell/marimba-like character (fundamental + a few decaying harmonics,
fast attack, exponential decay) in the spirit of Duolingo's cheerful lesson sounds,
without copying any actual audio - pure from-scratch synthesis, no external assets.
"""
import math
import struct
import wave
from pathlib import Path

OUT_DIR = Path(__file__).resolve().parent.parent / "app" / "src" / "main" / "res" / "raw"
SAMPLE_RATE = 44100


def bell_tone(freq_hz, duration_s, amplitude=0.5, harmonics=None, attack_ms=4.0, decay_k=None):
    """A short, percussive bell/marimba-like note: fundamental + decaying overtones."""
    if harmonics is None:
        harmonics = [(1, 1.0), (2, 0.45), (3, 0.22), (4, 0.10)]
    harmonics_total = sum(amp for _, amp in harmonics)
    n = int(SAMPLE_RATE * duration_s)
    attack_n = max(1, int(SAMPLE_RATE * attack_ms / 1000))
    k = decay_k if decay_k is not None else 5.5 / duration_s

    samples = []
    for i in range(n):
        t = i / SAMPLE_RATE
        env = (i / attack_n) if i < attack_n else math.exp(-k * (t - attack_n / SAMPLE_RATE))
        s = sum(h_amp * math.sin(2 * math.pi * freq_hz * h_num * t) for h_num, h_amp in harmonics)
        samples.append(amplitude * env * s / harmonics_total)
    return samples


def thud(freq_hz, duration_s, amplitude=0.5):
    """A duller, downward-bending note for the wrong-answer buzz."""
    n = int(SAMPLE_RATE * duration_s)
    k = 9.0 / duration_s
    samples = []
    for i in range(n):
        t = i / SAMPLE_RATE
        env = math.exp(-k * t)
        bend = freq_hz * (1.0 - 0.15 * (t / duration_s))
        s = 0.8 * math.sin(2 * math.pi * bend * t) + 0.3 * math.sin(2 * math.pi * bend * 2 * t)
        samples.append(amplitude * env * s / 1.1)
    return samples


def silence(duration_s):
    return [0.0] * int(SAMPLE_RATE * duration_s)


def write_wav(path: Path, samples: list[float]) -> None:
    with wave.open(str(path), "w") as wf:
        wf.setnchannels(1)
        wf.setsampwidth(2)
        wf.setframerate(SAMPLE_RATE)
        frames = b"".join(struct.pack("<h", max(-32767, min(32767, int(s * 32767)))) for s in samples)
        wf.writeframes(frames)


def main() -> None:
    OUT_DIR.mkdir(parents=True, exist_ok=True)

    # Correct: bright two-note bell ding, rising a major third (C6 -> E6).
    correct = bell_tone(1046.50, 0.16, amplitude=0.55) + bell_tone(1318.51, 0.30, amplitude=0.55)
    write_wav(OUT_DIR / "sfx_correct.wav", correct)

    # Wrong: short, dull, downward-bending double thud.
    incorrect = thud(233.08, 0.14, amplitude=0.5) + silence(0.02) + thud(174.61, 0.18, amplitude=0.45)
    write_wav(OUT_DIR / "sfx_incorrect.wav", incorrect)

    # Lesson complete: 4-note ascending bell fanfare (C5 E5 G5 C6), brighter timbre on the last note.
    complete = (
        bell_tone(523.25, 0.14, amplitude=0.5)
        + bell_tone(659.25, 0.14, amplitude=0.5)
        + bell_tone(783.99, 0.14, amplitude=0.5)
        + bell_tone(
            1046.50, 0.45, amplitude=0.6,
            harmonics=[(1, 1.0), (2, 0.5), (3, 0.3), (4, 0.15), (5, 0.08)],
            decay_k=3.2,
        )
    )
    write_wav(OUT_DIR / "sfx_complete.wav", complete)

    # Option tap: soft, short click.
    tap = bell_tone(880.0, 0.06, amplitude=0.3, harmonics=[(1, 1.0), (3, 0.3)], attack_ms=1.5, decay_k=45.0)
    write_wav(OUT_DIR / "sfx_tap.wav", tap)

    for f in sorted(OUT_DIR.glob("sfx_*.wav")):
        print(f.name, f.stat().st_size, "bytes")


if __name__ == "__main__":
    main()
