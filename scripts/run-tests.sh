#!/bin/bash

# Calculator Test Automation Script
# This script runs unit tests for the Calculator app

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo "========================================"
echo "  Calculator Test Automation"
echo "========================================"
echo ""

# Function to print colored output
print_info() {
    echo -e "${YELLOW}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[PASS]${NC} $1"
}

print_error() {
    echo -e "${RED}[FAIL]${NC} $1"
}

# Check if we're in the project root
if [ ! -f "settings.gradle.kts" ]; then
    print_error "Please run this script from the project root directory"
    exit 1
fi

# Clean previous test results
print_info "Cleaning previous test results..."
if [ -f "./gradlew.bat.bat" ]; then
    ./gradlew.bat.bat clean
else
    ./gradlew.bat clean
fi

# Run all unit tests
print_info "Running all unit tests..."
if ./gradlew.bat testDebugUnitTest; then
    print_success "All unit tests passed!"
else
    print_error "Some unit tests failed"
    exit 1
fi

echo ""
print_info "Running specific test: AdditionAndMultiplicationTest"
if ./gradlew.bat testDebugUnitTest --tests "com.example.calculator.domain.AdditionAndMultiplicationTest"; then
    print_success "Addition and Multiplication tests passed!"
else
    print_error "Addition and Multiplication tests failed"
    exit 1
fi

echo ""
print_info "Running CalculateUseCase tests..."
if ./gradlew.bat testDebugUnitTest --tests "com.example.calculator.domain.CalculateUseCaseTest"; then
    print_success "CalculateUseCase tests passed!"
else
    print_error "CalculateUseCase tests failed"
    exit 1
fi

echo ""
print_info "Running Repository tests..."
if ./gradlew.bat testDebugUnitTest --tests "com.example.calculator.data.CalculatorRepositoryImplTest"; then
    print_success "Repository tests passed!"
else
    print_error "Repository tests failed"
    exit 1
fi

# Generate test report
echo ""
print_info "Generating test report..."
TEST_REPORT="app/build/reports/tests/testDebugUnitTest/index.html"
if [ -f "$TEST_REPORT" ]; then
    print_success "Test report generated: $TEST_REPORT"
fi

echo ""
echo "========================================"
print_success "All tests completed successfully!"
echo "========================================"
