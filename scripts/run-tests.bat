@echo off
REM Calculator Test Automation Script for Windows
REM This script runs unit tests for the Calculator app

echo ========================================
echo   Calculator Test Automation
echo ========================================
echo.

REM Check if we're in the project root
if not exist "settings.gradle.kts" (
    echo [FAIL] Please run this script from the project root directory
    exit /b 1
)

echo [INFO] Cleaning previous test results...
call .\gradlew.bat clean
if errorlevel 1 (
    echo [FAIL] Clean failed
    exit /b 1
)

echo.
echo [INFO] Running all unit tests...
call .\gradlew.bat testDebugUnitTest
if errorlevel 1 (
    echo [FAIL] Some unit tests failed
    exit /b 1
)
echo [PASS] All unit tests passed!

echo.
echo [INFO] Running specific test: AdditionAndMultiplicationTest
call .\gradlew.bat testDebugUnitTest --tests "com.example.calculator.domain.AdditionAndMultiplicationTest"
if errorlevel 1 (
    echo [FAIL] Addition and Multiplication tests failed
    exit /b 1
)
echo [PASS] Addition and Multiplication tests passed!

echo.
echo [INFO] Running CalculateUseCase tests...
call .\gradlew.bat testDebugUnitTest --tests "com.example.calculator.domain.CalculateUseCaseTest"
if errorlevel 1 (
    echo [FAIL] CalculateUseCase tests failed
    exit /b 1
)
echo [PASS] CalculateUseCase tests passed!

echo.
echo [INFO] Running Repository tests...
call .\gradlew.bat testDebugUnitTest --tests "com.example.calculator.data.CalculatorRepositoryImplTest"
if errorlevel 1 (
    echo [FAIL] Repository tests failed
    exit /b 1
)
echo [PASS] Repository tests passed!

echo.
echo [INFO] Generating test report...
echo [PASS] Test report generated: app\build\reports\tests\testDebugUnitTest\index.html

echo.
echo ========================================
echo [PASS] All tests completed successfully!
echo ========================================
