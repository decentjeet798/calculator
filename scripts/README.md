# Calculator Test Automation Scripts

This directory contains automation scripts for testing the Calculator app.

## Available Scripts

### 1. `run-tests.sh` / `run-tests.bat`
Runs the unit test suite.

**Usage (Linux/Mac):**
```bash
./scripts/run-tests.sh
```

**Usage (Windows):**
```batch
scripts\run-tests.bat
```

**What it does:**
- Cleans previous test results
- Runs all unit tests
- Runs specific Addition and Multiplication tests
- Generates test reports

### 2. `run-all-tests.sh`
Comprehensive test suite with detailed reporting.

**Usage:**
```bash
./scripts/run-all-tests.sh
```

**What it does:**
- Builds the project
- Runs Domain Layer tests
- Runs Data Layer tests
- Runs all unit tests
- Generates coverage reports (if Jacoco is configured)
- Provides colored output with summaries

### 3. `run-instrumented-tests.sh`
Runs UI tests on connected devices or emulators.

**Usage:**
```bash
./scripts/run-instrumented-tests.sh
```

**Prerequisites:**
- Android device connected via USB with debugging enabled, OR
- Android emulator running

**What it does:**
- Installs debug APK
- Runs all instrumented tests (UI tests)
- Generates test reports

### 4. `pre-commit.sh`
Pre-commit hook to ensure tests pass before committing.

**Usage (Manual):**
```bash
./scripts/pre-commit.sh
```

**Setup as Git Hook:**
```bash
cp scripts/pre-commit.sh .git/hooks/pre-commit
chmod +x .git/hooks/pre-commit
```

## GitHub Actions Workflows

### CI Workflow (`.github/workflows/ci.yml`)
Triggered on:
- Push to `main` or `develop` branches
- Pull requests to `main` or `develop`

**What it does:**
- Sets up JDK 17
- Caches Gradle dependencies
- Runs Addition and Multiplication tests
- Uploads test results as artifacts

### Nightly Tests (`.github/workflows/nightly-tests.yml`)
Triggered:
- Daily at midnight UTC (schedule)
- Manually via workflow_dispatch

**What it does:**
- Runs complete unit test suite
- Uploads results
- Creates a GitHub issue on failure

## Test Reports

After running tests, reports are available at:

- **Unit Tests:** `app/build/reports/tests/testDebugUnitTest/index.html`
- **Instrumented Tests:** `app/build/reports/androidTests/connected/index.html`

## Running Tests Manually

### Run all tests
```bash
./gradlew test
```

### Run specific test class
```bash
./gradlew testDebugUnitTest --tests "com.example.calculator.domain.AdditionAndMultiplicationTest"
```

### Run specific test method
```bash
./gradlew testDebugUnitTest --tests "com.example.calculator.domain.AdditionAndMultiplicationTest.add two positive numbers"
```

### Run instrumented tests
```bash
./gradlew connectedDebugAndroidTest
```

## Continuous Integration

The project uses GitHub Actions for CI/CD. Status badges should be added to the main README.

To add badges:
```markdown
![CI](https://github.com/YOUR_USERNAME/YOUR_REPO/workflows/CI/badge.svg)
![Nightly Tests](https://github.com/YOUR_USERNAME/YOUR_REPO/workflows/Nightly%20Tests/badge.svg)
```
