# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is an Android Calculator app built with Kotlin and Jetpack Compose following Clean Architecture principles.

## Build Commands

This project uses Gradle with the Kotlin DSL. Use `./gradlew` (or `gradlew` on Windows) for all build operations.

### Common Development Commands

- **Build the project**: `./gradlew build`
- **Run all unit tests**: `./gradlew test`
- **Run a single test class**: `./gradlew test --tests "com.example.calculator.domain.CalculateUseCaseTest"`
- **Run a single test method**: `./gradlew test --tests "com.example.calculator.domain.CalculateUseCaseTest.add two numbers correctly"`
- **Run connected Android tests**: `./gradlew connectedAndroidTest`
- **Install debug APK to device**: `./gradlew installDebug`
- **Clean build artifacts**: `./gradlew clean`

### Troubleshooting

If you encounter dependency issues, try:
```bash
./gradlew clean build --refresh-dependencies
```

## Architecture

The app follows **Clean Architecture** with three distinct layers:

### Domain Layer (`domain/`)

The innermost layer containing pure business logic with no Android dependencies.

- **Models**: `CalculatorState` (holds display and operands) and `Operation` enum (ADD, SUBTRACT, MULTIPLY, DIVIDE)
- **Repository Interface**: `CalculatorRepository` - defines contracts for all calculator operations
- **Use Cases**: Each use case is a single-responsibility class:
  - `CalculateUseCase` - performs arithmetic calculation
  - `AppendNumberUseCase` - adds digits to current input
  - `SetOperationUseCase` - sets arithmetic operation
  - `ClearCalculatorUseCase` - resets calculator state
  - `DeleteLastUseCase` - removes last character
  - `ToggleSignUseCase` - negates current value
  - `AddDecimalUseCase` - adds decimal point

### Data Layer (`data/`)

Contains the repository implementation.

- `CalculatorRepositoryImpl` - Implements calculator logic including:
  - Floating-point arithmetic
  - State transformation logic
  - Edge case handling (division by zero, formatting)

### Presentation Layer (`presentation/`)

Android-specific UI code using Jetpack Compose.

- **ViewModel**: `CalculatorViewModel` manages UI state and exposes methods for user actions. Uses `mutableStateOf` for Compose integration.
- **Screen**: `CalculatorScreen` is the main composable rendering the calculator UI
- **Components**: `CalculatorButton` - reusable button with dynamic styling based on type (number/operator/action)

### Dependency Flow

```
Presentation (ViewModel) -> Domain (Use Cases) -> Domain (Repository Interface)
                                              ^
                                              |
Data (RepositoryImpl) -----------------------
```

Inner layers (Domain) do not depend on outer layers (Data, Presentation).

## State Management

`CalculatorState` tracks:
- `display` - String shown to user
- `firstOperand` - Stored first number (empty string initially)
- `secondOperand` - Stored second number (empty string initially)
- `operation` - Selected operation (null initially)
- `shouldResetDisplay` - Flag to clear display on next number entry

## Dependency Injection

Currently using manual constructor injection in `MainActivity`. The comment indicates a real app should use Hilt or Koin for DI.

When adding new use cases, update both the use case file and the ViewModel constructor, then wire it in `MainActivity`.

## Testing

Unit tests are in `app/src/test/java/`:
- Domain tests: `CalculateUseCaseTest`
- Data tests: `CalculatorRepositoryImplTest`

Tests use JUnit 4 with descriptive test names in backticks (Kotlin feature).

## Test Automation

The project includes comprehensive test automation scripts in the `scripts/` directory:

### Shell Scripts (Linux/Mac/Git Bash)

- **`scripts/run-tests.sh`** - Quick test runner for unit tests
- **`scripts/run-all-tests.sh`** - Comprehensive test suite with detailed reporting
- **`scripts/run-instrumented-tests.sh`** - UI tests on connected devices/emulators
- **`scripts/pre-commit.sh`** - Pre-commit hook to validate tests pass

**Make scripts executable:**
```bash
chmod +x scripts/*.sh
```

### Batch Scripts (Windows)

- **`scripts\run-tests.bat`** - Windows test runner

### GitHub Actions CI/CD

Automated workflows in `.github/workflows/`:

- **`ci.yml`** - Runs on push/PR to main/develop branches
- **`nightly-tests.yml`** - Daily scheduled full test run at midnight UTC

**CI Features:**
- JDK 17 setup with Gradle caching
- Automated test execution
- Artifact upload for test reports
- Issue creation on nightly test failures

### Running Tests with Scripts

```bash
# Quick unit tests
./scripts/run-tests.sh

# Full test suite
./scripts/run-all-tests.sh

# UI tests (requires device/emulator)
./scripts/run-instrumented-tests.sh
```

### Test Reports

After running tests, view HTML reports at:
- Unit Tests: `app/build/reports/tests/testDebugUnitTest/index.html`
- Instrumented Tests: `app/build/reports/androidTests/connected/index.html`

## Instrumented Tests (UI Tests)

UI automation tests are in `app/src/androidTest/java/com/example/calculator/CalculatorUiTest.kt`

These tests:
- Run on actual devices or emulators
- Test user interactions (button clicks, calculations)
- Verify UI state and displayed results
- Cover addition, multiplication, clear, delete operations

**Requirements:**
- Connected Android device with USB debugging, OR
- Running Android emulator

## Project Configuration

- **Minimum SDK**: 24 (Android 7.0)
- **Target/Compile SDK**: 35 (Android 15)
- **Kotlin**: 2.0.0
- **AGP**: 8.8.0
- **Compose BOM**: 2025.02.00

Uses Gradle Version Catalog (`gradle/libs.versions.toml`) for dependency management.
