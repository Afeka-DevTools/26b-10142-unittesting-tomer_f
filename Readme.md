# 26B-10142 - Unit Testing Assignment (`App.java`)

JUnit 5 unit-test suite for the utility class
[`App.java`](app/src/main/java/org/example/App.java). The suite lives in
[`AppTests.java`](app/src/test/java/org/example/AppTests.java) and achieves
**100% branch coverage** of every method in `App` (verified with JaCoCo).

---

## 👥 Team members

> **Fill in your team members here before submitting.**

206558470 / Tomerfeldon1@gmail.com

---

## 📦 What is being tested

`App` is a static utility class with 11 methods. `AppTests` contains **64 tests**
grouped by method (using JUnit 5 `@Nested` classes), covering happy paths, all
logical branches, boundary values, and invalid input (including `null` and
exception cases).

| Method | Tests | Notes |
|--------|-------|-------|
| `add(int,int)` | 5 | includes integer-overflow wrap-around |
| `isPrime(int)` | 8 | `n<2`, 2, squares, large prime/composite |
| `reverse(String)` | 6 | empty, single char, `null` → NPE |
| `factorial(int)` | 6 | 0/1 boundary, 12 (max safe int), 13 overflow, negative → exception |
| `isPalindrome(String)` | 7 | punctuation/case, empty, `null` → NPE |
| `fibonacciUpTo(int)` | 5 | 0, 1, inclusive boundary, negative → exception |
| `charFrequency(String)` | 5 | repeats, empty, `null` → NPE |
| `isAnagram(String,String)` | 7 | whitespace/case, length mismatch, `null` → NPE |
| `average(int[])` | 4 | single, negatives, empty → exception |
| `filterEvens(List)` | 6 | negatives/zero, `null` → NPE |
| `mostCommonWord(String)` | 5 | case/punctuation, `""` quirk, `null` → NPE |

---

## ✅ Prerequisites

- **JDK 21 or newer** installed and on your `PATH`
  (verify with `java -version`). The Gradle build declares a **Java 21
  toolchain** and will auto-download JDK 21 if it is not already present.
- **Git** (to clone the repository).
- No global Gradle install is needed - the project ships with the Gradle
  **wrapper** (`gradlew` / `gradlew.bat`), which downloads Gradle 9.1.0 on first run.
- An internet connection on the first run (to fetch Gradle, the JUnit/JaCoCo
  dependencies, and - if needed - the Java 21 toolchain).

---

## 🚀 How to run the tests (clone → build → test)

### 1. Clone the repository

```bash
git clone <YOUR-REPOSITORY-URL>.git
cd <REPOSITORY-FOLDER>
```

### 2. Build the project (compiles main + test sources)

**Windows (PowerShell / CMD):**
```bat
.\gradlew.bat build
```

**macOS / Linux:**
```bash
./gradlew build
```

### 3. Run the tests

**Windows:**
```bat
.\gradlew.bat test
```

**macOS / Linux:**
```bash
./gradlew test
```

A successful run ends with:

```
BUILD SUCCESSFUL in Xs
```

> **Tip - force a re-run.** Gradle skips tests that are up-to-date. To run them
> again from scratch, use `./gradlew clean test` (Windows: `.\gradlew.bat clean test`).

### 4. View the test report

Open the HTML report in a browser:

```
app/build/reports/tests/test/index.html
```

---

## 📊 How to measure code coverage yourself (JaCoCo)

The build is pre-configured with the **JaCoCo** coverage plugin.

### Run tests + generate the coverage report

**Windows:**
```bat
.\gradlew.bat clean test jacocoTestReport
```

**macOS / Linux:**
```bash
./gradlew clean test jacocoTestReport
```

### Open the coverage report

```
app/build/reports/jacoco/test/html/index.html
```

**What confirms full coverage:** in the HTML report, the `org.example` →
`App` row shows **Missed Branches = 0 / 100% branch coverage**. Every method
row (except the implicit constructor - see below) shows 100% for both
*Instructions* and *Branches*. The machine-readable numbers are also in
`app/build/reports/jacoco/test/jacocoTestReport.xml`.

> **Expected result:** 26/26 branches covered (100%), all 11 methods at 100%
> line coverage. The only uncovered element is `App`'s auto-generated default
> constructor, because `App` is a static utility class that is never
> instantiated. This is expected and does not represent a missing test path.

---

## 🗂️ Project structure

```
.
├── Readme.md                      ← you are here
├── gradlew / gradlew.bat          ← Gradle wrapper (no local Gradle needed)
├── settings.gradle.kts
├── app/
│   ├── build.gradle.kts           ← JUnit 5 + JaCoCo configuration
│   └── src/
│       ├── main/java/org/example/App.java        ← code under test (unmodified)
│       └── test/java/org/example/AppTests.java   ← the test suite (64 tests)
├── logs/
│   ├── LEARNING.md                ← learning-phase conversation log
│   └── COPILOT.md                 ← test-writing-phase conversation log
└── chats/                         ← raw conversation transcripts (add these - see below)
```

---

## 📁 Submission checklist

- [ ] Fill in **team member names** above.
- [ ] Add the raw conversation transcripts to the **`chats/`** folder in the
      GitHub repository.
- [ ] Confirm `logs/LEARNING.md` and `logs/COPILOT.md` are present and filled in.
- [ ] Push everything to GitHub.
