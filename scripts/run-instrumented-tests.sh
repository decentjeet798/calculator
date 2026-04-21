#!/bin/bash

# Instrumented test automation script
# Runs UI tests on connected device or emulator

set -e

YELLOW='\033[1;33m'
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m'

print_info() {
    echo -e "${YELLOW}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Check if we're in the project root
if [ ! -f "settings.gradle.kts" ]; then
    print_error "Please run this script from the project root directory"
    exit 1
fi

echo "========================================"
echo "  Instrumented Test Automation"
echo "========================================"
echo ""

# Check if device is connected
print_info "Checking for connected devices..."
if ! adb devices | grep -q "device$"; then
    print_error "No Android device or emulator connected!"
    echo ""
    echo "Please either:"
    echo "  1. Connect an Android device with USB debugging enabled"
    echo "  2. Start an emulator: emulator -avd <avd_name>"
    exit 1
fi

DEVICE=$(adb devices | grep "device$" | head -1 | awk '{print $1}')
print_success "Device found: $DEVICE"

# Install debug APK
print_info "Installing debug APK..."
./gradlew.bat installDebug
print_success "APK installed"

# Run instrumented tests
print_info "Running instrumented tests..."
./gradlew.bat connectedDebugAndroidTest

if [ $? -eq 0 ]; then
    print_success "All instrumented tests passed!"
else
    print_error "Some instrumented tests failed"
    exit 1
fi

# Generate report
print_info "Generating test report..."
REPORT_DIR="app/build/reports/androidTests/connected"
if [ -d "$REPORT_DIR" ]; then
    print_success "Report available at: $REPORT_DIR/index.html"
fi

echo ""
echo "========================================"
print_success "Instrumented tests completed!"
echo "========================================"
