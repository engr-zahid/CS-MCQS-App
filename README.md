# Computer Science MCQS

A native Android app for practicing Computer Science multiple-choice questions — 27 subjects, **87,000+ questions**, organized by topic, with spaced recall of wrong answers and no artificial lesson locks. Built with Kotlin and Jetpack Compose.

<p>
  <img alt="Platform" src="https://img.shields.io/badge/platform-Android-3DDC84">
  <img alt="Min SDK" src="https://img.shields.io/badge/minSdk-24-blue">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF">
</p>

---

## Contents

- [What this is](#what-this-is)
- [Features](#features)
- [Subjects](#subjects)
- [Screens at a glance](#screens-at-a-glance)
- [Tech stack](#tech-stack)
- [Project structure](#project-structure)
- [Getting started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Clone and open](#clone-and-open)
  - [Build and run from Android Studio](#build-and-run-from-android-studio)
  - [Build from the command line](#build-from-the-command-line)
  - [Install a release APK on a device](#install-a-release-apk-on-a-device)
- [How to use the app](#how-to-use-the-app)
- [How the data pipeline works](#how-the-data-pipeline-works)
- [Architecture notes](#architecture-notes)
- [Regenerating the bundled content](#regenerating-the-bundled-content)
- [Troubleshooting](#troubleshooting)
- [Credits](#credits)
- [License](#license)

---

## What this is

**Computer Science MCQS** turns a large collection of scraped CS multiple-choice-question banks into a single, polished, Duolingo-styled study app. There are no lesson locks and no hearts/lives system — you open a subject (or a topic inside it), answer as many questions as you like, and the app tracks your mastery per question. Questions you get wrong resurface a few questions later for spaced recall instead of disappearing or reappearing immediately.

## Features

- **27 subjects, 87,000+ questions** — from Computer Fundamentals through AI, Compiler Design, and Cyber Security.
- **Continuous practice, no locks** — tap a subject and start answering; nothing is gated behind stars or streak requirements.
- **Topic drill-down** — most subjects break down into topics (pulled from the id ranges of the original source material); pick a topic to practice just that slice.
- **Spaced recall** — a wrong answer isn't lost or repeated instantly; it resurfaces a few questions later. A correct answer retires a question for good.
- **"Pick up where you left off"** — the home screen resumes you straight into the last subject/topic you were practicing.
- **Progress tracking** — per-subject and overall mastery percentages, today's question count, and running accuracy, all shown on the home screen.
- **Bookmarks** — bookmark any question mid-quiz; browse bookmarks by subject → topic → question, and start a review session scoped to just your bookmarked questions.
- **Share & copy** — share a question (with options and the correct answer) to any app, or copy it to the clipboard.
- **XP & streaks** — light gamification: XP per correct answer, a daily streak that decays if you skip a day.
- **Custom sound effects** — bell/marimba-style correct/incorrect/complete/tap sounds, synthesized from scratch (no external audio assets).
- **Dark, Duolingo-style UI** built entirely in Jetpack Compose, with a navigation drawer (Share App / Bookmarks / Credits / Reset Progress).
- **Fully offline** — all question banks ship inside the APK; nothing is fetched from the network.

## Subjects

| Subject | Questions |
|---|---:|
| Computer Fundamentals | 11,330 |
| Computer Fundamentals (Pak MCQs) | 2,521 |
| ICT | 11,612 |
| IT Knowledge | 2,006 |
| MS Office | 2,666 |
| HTML | 1,437 |
| C++ Programming | 1,636 |
| Java Programming | 1,638 |
| Object Oriented Programming | 890 |
| Data Structures | 1,837 |
| Digital Logic Design | 772 |
| Computer Organization & Architecture | 760 |
| Operating Systems | 4,982 |
| OS Architecture | 1,407 |
| Database Management Systems | 1,571 |
| Microprocessors | 999 |
| Embedded Systems | 1,000 |
| Networking & Data Communication | 11,120 |
| Network Security | 882 |
| Cyber Security | 976 |
| Cloud Computing | 928 |
| Internet of Things | 992 |
| Software Engineering | 2,742 |
| Theory of Computation | 409 |
| Compiler Design | 498 |
| Artificial Intelligence | 742 |
| Computer Science (General) | 19,309 |

Subjects are ordered basics → advanced, and this table (plus the in-app order) is generated from `app/src/main/assets/subjects_manifest.txt`.

## Screens at a glance

- **Home** — a scrollable list of all subjects with per-subject progress bars, a resume card, and a Today / Mastered / Accuracy stats strip.
- **Topics** — a Duolingo-style winding path of topics for subjects that have them, showing per-topic completion.
- **Quiz** — the practice screen: question, four options, a progress bar, combo/XP feedback, and bookmark/share/copy actions.
- **Bookmarks** — subject list → topic list → bookmarked questions, each level showing only what actually has bookmarks.

## Tech stack

- **Kotlin** + **Jetpack Compose** (Material 3), single-Activity, Navigation-Compose for routing.
- **MVVM** — `ViewModel` + `StateFlow`, manual dependency injection via a small `AppContainer` (no Hilt/Dagger).
- **Room** for writable local progress/state (`progress.db`): per-question mastery, XP/streak, bookmarks, and a precomputed per-subject aggregates table so the home screen never has to open a content database.
- **Raw SQLite** for the read-only, bundled question banks (one `.sqlite` file per subject in `assets/databases/`, copied to app-private storage on first use).
- **Python 3** data pipeline (not part of the Android build) that cleans the raw scraped databases and derives topic ranges — see [How the data pipeline works](#how-the-data-pipeline-works).

## Project structure

```
MCQS App/
├── app/
│   ├── src/main/
│   │   ├── kotlin/com/mcqsapp/quiz/
│   │   │   ├── AppContainer.kt          # manual DI container
│   │   │   ├── MCQSApplication.kt       # Application class, kicks off aggregate backfill
│   │   │   ├── MainActivity.kt          # single Activity, hosts splash + Compose tree
│   │   │   ├── data/
│   │   │   │   ├── content/             # read-only question banks (QuestionRepository, Subject, Topic)
│   │   │   │   └── progress/            # Room: mastery, XP/streak, bookmarks, aggregates
│   │   │   ├── sound/                   # SoundPlayer for synthesized SFX
│   │   │   └── ui/
│   │   │       ├── subjects/            # home screen
│   │   │       ├── topics/              # topic drill-down
│   │   │       ├── quiz/                # practice session screen
│   │   │       ├── bookmarks/           # bookmarks drill-down + review quiz
│   │   │       ├── splash/              # splash screen
│   │   │       ├── components/          # shared buttons/badges
│   │   │       └── theme/               # color palette + Compose theme
│   │   ├── assets/
│   │   │   ├── databases/               # one .sqlite per subject (generated, bundled)
│   │   │   └── subjects_manifest.txt    # slug|name|emoji|color|questionCount, curated order
│   │   └── res/                         # icons, splash strings, synthesized sound raws
│   └── build.gradle.kts
├── Databases/                            # raw scraped source .sqlite files (input to the pipeline)
├── scripts/
│   ├── prepare_assets.py                # cleans raw DBs -> app/src/main/assets/databases/*.sqlite
│   ├── build_topics.py                  # derives topic id-ranges -> topics table per subject db
│   ├── generate_sounds.py               # synthesizes the four SFX WAV files
│   └── legacy_topics/                   # source material build_topics.py parses topic ranges from
├── build.gradle.kts / settings.gradle.kts / gradle.properties
└── gradlew / gradlew.bat
```

## Getting started

### Prerequisites

- **Android Studio** (Koala/2024.1 or newer recommended) with the Android SDK installed.
- **JDK 17** (Android Studio bundles a compatible JDK; you don't need to install one separately).
- An Android device or emulator running **Android 7.0 (API 24)** or newer.
- Python 3.9+ is only needed if you want to *regenerate* the bundled question databases or sounds — not required to just build and run the app, since the generated assets are already checked into `app/src/main/assets/`.

### Clone and open

```bash
git clone https://github.com/engr-zahid/CS-MCQS-App.git
cd CS-MCQS-App
```

Open the project root (`CS-MCQS-App/`) in Android Studio via **File → Open**. Let it sync Gradle on first open — this downloads dependencies and can take a few minutes.

### Build and run from Android Studio

1. Wait for the Gradle sync to finish (progress bar in the bottom status bar).
2. Pick a device: either an emulator (**Tools → Device Manager → Create device**, any phone profile, API 24+) or a physical Android device with USB debugging enabled.
3. Click **Run ▶** (or `Shift+F10`). Android Studio builds the debug APK and installs it.

### Build from the command line

From the project root:

```bash
# Windows
gradlew.bat assembleDebug

# macOS / Linux
./gradlew assembleDebug
```

The output APK lands at `app/build/outputs/apk/debug/app-debug.apk`. Install it on a connected device/emulator with:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

To build a release APK instead: `gradlew.bat assembleRelease` (unsigned by default — sign it yourself before distributing, or stick with `assembleDebug` for local testing since debug builds are auto-signed with the debug keystore).

### Install a release APK on a device

If you just want the finished app on your phone without building it yourself:

1. Get an `app-debug.apk` or signed `app-release.apk` (build it yourself as above, or from wherever it's been shared with you).
2. Copy it to your phone and open it, or run `adb install -r path/to/app.apk` with the phone connected over USB (with USB debugging enabled).
3. Android will warn about installing from an unknown source the first time — allow it for this install.

## How to use the app

1. **Launch** — a short splash screen shows, then the home screen loads.
2. **Pick a subject** — tap any row. Subjects with defined topics take you to a topic list first; the rest (e.g. Microprocessors) go straight into practice.
3. **Practice** — read the question, tap an option, then **CHECK**. The app reveals whether you were right, shows an explanation if one exists, and — if you'd gotten this question wrong before — flags that. Tap **CONTINUE** to move on.
   - A **correct** answer retires that question for good (it won't reappear in that subject/topic again).
   - A **wrong** answer is reinserted a few questions further down the queue, so it comes back for a second try soon — not immediately, not never.
4. **Bookmark, share, or copy** a question — icons at the top of the quiz screen. Bookmarking persists across sessions.
5. **Resume** — back on the home screen, a "Pick up where you left off" card jumps straight back into your last subject/topic.
6. **Review bookmarks** — open the drawer (☰, top-left) → **Bookmarks** → pick a subject → pick a topic → tap any question to start a quiz session containing *only* your bookmarked questions in that topic.
7. **Track progress** — each subject row on the home screen shows a progress bar and "mastered / total" count; the stats strip up top shows today's activity, total mastered, and running accuracy.
8. **Reset progress** — drawer → **Reset All Progress** — clears all mastery, XP, streak, and bookmarks. This can't be undone.
9. **Share the app** or view **Credits** from the same drawer.

## How the data pipeline works

The Python scripts in `scripts/` are **not** part of the Android build — they're one-off/occasional tools you run manually to (re)generate the assets that get bundled into the app. You only need to touch these if you're changing the source question banks or adding new subjects.

1. **`prepare_assets.py`** — reads each subject's raw scraped database from `Databases/`, cleans up text (whitespace, HTML entities, a scraper bug that mangled whole numbers into floats like `3.0`), drops only the rows whose stated answer doesn't match any of the four options, and writes a clean `questions(id, question, option_a..d, correct_index, explanation)` table to `app/src/main/assets/databases/<slug>.sqlite`. It also writes `subjects_manifest.txt`, whose line order is the single source of truth for which subjects exist and what order they're shown in.

   ```bash
   python scripts/prepare_assets.py
   ```

2. **`build_topics.py`** — parses the topic names and question-id ranges out of a legacy Android app's source (checked in under `scripts/legacy_topics/`) and writes a `topics(id, name, start_id, end_id, sort_order)` table into each matching subject's bundled `.sqlite`. This is what powers the topic drill-down screen.

   ```bash
   python scripts/build_topics.py
   ```

3. **`generate_sounds.py`** — synthesizes the four UI sound effects (correct / incorrect / complete / tap) as WAV files directly into `app/src/main/res/raw/`. No external audio is used — everything is generated from sine waves + harmonics in code.

   ```bash
   python scripts/generate_sounds.py
   ```

After running any of these, rebuild the app so the updated assets get repackaged into the APK.

## Architecture notes

- **Two separate SQLite stores**: the 27 per-subject question banks are bundled, read-only assets (`ContentDatabaseProvider` copies each one to app-private storage on first use and caches the open connection); a single Room database (`progress.db`) holds everything writable — per-question mastery, XP/streak, bookmarks, and a precomputed `subject_aggregates` table.
- **No eager scanning of content databases** — the home screen reads only from the Room-backed aggregates table (kept fresh incrementally as you answer questions, with a one-time background backfill on first launch) so it never has to open all 27 subject databases at once.
- **Continuous practice queue** — `QuizViewModel` loads a subject's (or topic's) questions in id order into an in-memory queue; correct answers remove a question permanently, wrong answers get reinserted a few positions ahead for spaced recall.
- **Manual DI** — a single `AppContainer`, created in `MCQSApplication.onCreate()`, holds all repositories and is threaded through the Compose navigation graph — no DI framework.

## Regenerating the bundled content

If you want to add a new subject or fix source data:

1. Add the raw scraped `.sqlite` to `Databases/` and register it in the `SUBJECTS` list in `scripts/prepare_assets.py` (this list also controls display order).
2. Run `python scripts/prepare_assets.py`.
3. If the subject should have topics, add its mapping to `scripts/build_topics.py` and run it.
4. Rebuild the app.

## Troubleshooting

- **`Couldn't delete .../R.jar` or other file-lock errors during a Gradle build**: usually means another Gradle daemon (e.g. Android Studio's own build) is running concurrently. Close/stop other builds, or run `gradlew --stop` first.
- **Room crash on launch: "Room cannot verify the data integrity... Expected identity hash..."**: this means the app's local database on your device/emulator is out of sync with an older schema. Clear the app's data (Settings → Apps → Computer Science MCQS → Storage → Clear Data) and relaunch.
- **Emulator won't start / stays "offline"**: restart the emulator process, or create a fresh AVD via Android Studio's Device Manager (API 24+, any phone profile).
- **Gradle sync fails on first open**: make sure you have a working internet connection for the first sync (dependencies need to download) and that Android Studio's bundled JDK is being used.

## Credits

**Computer Science MCQS**
Designed & Developed by **Zahid Ali**
Lecturer, Computer Science — GC Daggar, Buner

Question content adapted from a collection of scraped Computer Science MCQ databases; topic definitions derived from a legacy Android app's source material.

## License

No license file is currently included in this repository. All rights reserved by the author unless a license is added.
