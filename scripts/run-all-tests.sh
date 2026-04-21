#!/bin/bash

# Comprehensive test automation script
# Runs all unit tests, coverage reports, and generates reports

set -e

RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

print_header() {
    echo ""
    echo -e "${BLUE}========================================${NC}"
    echo -e "${BLUE}$1${NC}"
    echo -e "${BLUE}========================================${NC}"
    echo ""
}

print_success() {
    echo -e "${GREEN}✓${NC} $1"
}

print_error() {
    echo -e "${RED}✗${NC} $1"
}

print_info() {
    echo -e "${YELLOW}ℹ${NC} $1"
}

# Check if we're in the project root
if [ ! -f "settings.gradle.kts" ]; then
    print_error "Please run this script from the project root directory"
    exit 1
fi

print_header "CALCULATOR TEST SUITE"

# Clean previous results
print_info "Cleaning previous test results..."
./gradlew.bat clean

# Build the project
print_header "BUILDING PROJECT"
./gradlew.bat build -x test
print_success "Build successful"

# Run Domain Tests
print_header "DOMAIN LAYER TESTS"

print_info "Running Addition and Multiplication tests..."
./gradlew.bat testDebugUnitTest --tests "com.example.calculator.domain.AdditionAndMultiplicationTest"
print_success "Addition and Multiplication tests passed"

print_info "Running CalculateUseCase tests..."
./gradlew.bat testDebugUnitTest --tests "com.example.calculator.domain.CalculateUseCaseTest"
print_success "CalculateUseCase tests passed"

# Run Data Tests
print_header "DATA LAYER TESTS"

print_info "Running Repository tests..."
./gradlew.bat testDebugUnitTest --tests "com.example.calculator.data.CalculatorRepositoryImplTest"
print_success "Repository tests passed"

# All unit tests
print_header "ALL UNIT TESTS"
./gradlew.bat testDebugUnitTest
print_success "All unit tests passed"

# Generate coverage report (if jacoco is configured)
if grep -q "jacoco" app/build.gradle.kts 2>/dev/null; then
    print_header "GENERATING COVERAGE REPORT"
    ./gradlew.bat jacocoTestReport
    print_success "Coverage report generated"
fi

# Summary
print_header "TEST SUMMARY"

TEST_REPORT_DIR="app/build/reports/tests/testDebugUnitTest"
if [ -d "$TEST_REPORT_DIR" ]; then
    print_info "Test report location: $TEST_REPORT_DIR/index.html"

    # Count test results
    if [ -f "$TEST_REPORT_DIR/index.html" ]; then
        PASSED=$(grep -o "passed" "$TEST_REPORT_DIR/index.html" | wc -l || echo "0")
        FAILED=$(grep -o "failed" "$TEST_REPORT_DIR/index.html" | wc -l || echo "0")
        print_info "Passed tests: $PASSED"
        print_info "Failed tests: $FAILED"
    fi
fi

print_header "✅ ALL TESTS COMPLETED SUCCESSFULLY"
echo ""
