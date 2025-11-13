#!/bin/bash

# Script to run tests with coverage report for the LIAR dataset project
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
echo "Running tests with coverage..."
echo "======================================"
mvn clean test jacoco:report

echo ""
echo "======================================"
echo "Test execution completed successfully!"
echo "======================================"
echo ""
echo "Reports are available at:"
echo "  - Test reports: ${PROJECT_ROOT}/target/surefire-reports/"
echo "  - Coverage report: ${PROJECT_ROOT}/target/site/jacoco/index.html"
echo "======================================"
echo ""
echo "To view coverage report, open:"
echo "  open ${PROJECT_ROOT}/target/site/jacoco/index.html"
echo "======================================"
