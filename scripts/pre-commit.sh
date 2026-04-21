#!/bin/bash

# Pre-commit hook script
# Run this script before committing to ensure tests pass

set -e

echo "Running pre-commit checks..."

# Run unit tests
echo "Running unit tests..."
./gradlew.bat testDebugUnitTest --tests "com.example.calculator.domain.AdditionAndMultiplicationTest"

if [ $? -eq 0 ]; then
    echo "✅ All tests passed! Ready to commit."
    exit 0
else
    echo "❌ Tests failed. Please fix before committing."
    exit 1
fi
