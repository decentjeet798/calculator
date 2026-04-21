# Calculator

A simple calculator app built with Kotlin and Jetpack Compose using Clean Architecture principles.

## Features

- Basic arithmetic operations: addition, subtraction, multiplication, division
- Clean Architecture with separation of concerns:
  - **Domain Layer**: Contains business logic (use cases, models, repository interfaces)
  - **Data Layer**: Implements repository interfaces with data operations
  - **Presentation Layer**: UI components and ViewModels
- Jetpack Compose for modern UI
- Support for dark and light themes

## Architecture Overview

### Domain Layer (`domain/`)
- **Models**: `CalculatorState`, `Operation`
- **Repository Interface**: Defines contracts for data operations
- **Use Cases**: Single-responsibility classes for each operation
  - `CalculateUseCase`
  - `AppendNumberUseCase`
  - `SetOperationUseCase`
  - `ClearCalculatorUseCase`
  - `DeleteLastUseCase`
  - `ToggleSignUseCase`
  - `AddDecimalUseCase`

### Data Layer (`data/`)
- **CalculatorRepositoryImpl**: Implements calculator logic

### Presentation Layer (`presentation/`)
- **CalculatorViewModel**: Manages UI state and handles user actions
- **CalculatorScreen**: Main UI composable
- **CalculatorButton**: Reusable button component

## Build Commands

### Build the project
```bash
./gradlew build
```

### Run tests
```bash
./gradlew test
```

### Run connected Android tests
```bash
./gradlew connectedAndroidTest
```

### Run a single test class
```bash
./gradlew test --tests "com.example.calculator.domain.CalculateUseCaseTest"
```

### Run a single test method
```bash
./gradlew test --tests "com.example.calculator.domain.CalculateUseCaseTest.add two numbers correctly"
```

### Install debug APK
```bash
./gradlew installDebug
```

### Clean build
```bash
./gradlew clean
```

## Project Structure

```
app/src/main/java/com/example/calculator/
├── data/
│   └── CalculatorRepositoryImpl.kt
├── domain/
│   ├── model/
│   │   ├── CalculatorState.kt
│   │   └── Operation.kt
│   ├── repository/
│   │   └── CalculatorRepository.kt
│   └── usecase/
│       ├── AddDecimalUseCase.kt
│       ├── AppendNumberUseCase.kt
│       ├── CalculateUseCase.kt
│       ├── ClearCalculatorUseCase.kt
│       ├── DeleteLastUseCase.kt
│       ├── SetOperationUseCase.kt
│       └── ToggleSignUseCase.kt
├── presentation/
│   ├── CalculatorScreen.kt
│   ├── components/
│   │   └── CalculatorButton.kt
│   └── viewmodel/
│       └── CalculatorViewModel.kt
├── ui/theme/
│   ├── Color.kt
│   ├── Theme.kt
│   └── Type.kt
└── MainActivity.kt
```

## Dependencies

- Kotlin 2.0.0
- Android Gradle Plugin 8.8.0
- Jetpack Compose 2025.02.00
- Material3
- JUnit 4 for unit tests
