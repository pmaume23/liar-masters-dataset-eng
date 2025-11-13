#!/bin/bash

# Script to build and run the LIAR dataset project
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

# Navigate to project root (3 levels up from src/main/automation_scripts)
PROJECT_ROOT="$SCRIPT_DIR/../../.."
cd "$PROJECT_ROOT"

echo "======================================"
echo "Working directory: $(pwd)"
echo "======================================"

echo ""
echo "======================================"
echo "Building the project..."
echo "======================================"
mvn clean install -DskipTests

echo ""
echo "======================================"
echo "Running LiarMain application..."
echo "======================================"
mvn scala:run -DmainClass=com.physie.LiarMain

echo ""
echo "======================================"
echo "Execution completed successfully!"
echo "======================================"
