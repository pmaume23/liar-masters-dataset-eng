#!/bin/bash

# Script to run tests for the LIAR dataset project
# Author: Physiwell Maume

set -e  # Exit on any error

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
echo "Running all test cases..."
echo "======================================"
mvn clean test

echo ""
echo "======================================"
echo "Test execution completed successfully!"
echo "======================================"
echo ""
echo "Test reports are available at:"
echo "  - ${PROJECT_ROOT}/target/surefire-reports/"
echo "======================================"
