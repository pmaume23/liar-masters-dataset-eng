#!/bin/bash

# Script to run specific test class for the LIAR dataset project
# Author: Physiwell Maume
# Usage: ./run_specific_test.sh <TestClassName>
# Example: ./run_specific_test.sh LoadTestDataSpec

set -e  # Exit on any error

# Check if test class name is provided
if [ $# -eq 0 ]; then
    echo "Error: No test class name provided"
    echo "Usage: $0 <TestClassName>"
    echo "Example: $0 LoadTestDataSpec"
    exit 1
fi

TEST_CLASS=$1

# Set Java 17 for this script execution
echo "======================================"
echo "Setting Java 17 for this session..."
echo "======================================"
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
export PATH="$JAVA_HOME/bin:$PATH"

# Verify Java version
echo "Java version in use:"
java -version
echo ""

# Get the directory where this script is located
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"

# Navigate to project root (3 levels up from src/test/automation_scripts)
PROJECT_ROOT="$SCRIPT_DIR/../../.."
cd "$PROJECT_ROOT"

echo "======================================"
echo "Working directory: $(pwd)"
echo "======================================"

echo ""
echo "======================================"
echo "Running test class: $TEST_CLASS"
echo "======================================"
mvn test -Dsuites="**/${TEST_CLASS}.class"

echo ""
echo "======================================"
echo "Test execution completed successfully!"
echo "======================================"
echo ""
echo "Test reports are available at:"
echo "  - ${PROJECT_ROOT}/target/surefire-reports/"
echo "======================================"
