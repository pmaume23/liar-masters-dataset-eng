# Test Automation Scripts

This directory contains automation scripts for running tests in the LIAR dataset project.

## Available Scripts

### 1. `run_tests.sh`
Runs all test cases in the project.

**Usage:**
```bash
cd src/test/automation_scripts
./run_tests.sh
```

**What it does:**
- Sets Java 17 environment for the session
- Cleans previous build artifacts
- Runs all test cases
- Displays test results
- Shows location of test reports

---

### 2. `run_specific_test.sh`
Runs a specific test class.

**Usage:**
```bash
cd src/test/automation_scripts
./run_specific_test.sh <TestClassName>
```

**Example:**
```bash
./run_specific_test.sh LoadTestDataSpec
```

**What it does:**
- Sets Java 17 environment for the session
- Runs only the specified test class
- Displays test results
- Shows location of test reports

---

### 3. `run_tests_with_coverage.sh`
Runs all tests and generates a code coverage report.

**Usage:**
```bash
cd src/test/automation_scripts
./run_tests_with_coverage.sh
```

**What it does:**
- Sets Java 17 environment for the session
- Cleans previous build artifacts
- Runs all test cases
- Generates JaCoCo coverage report
- Displays locations of both test and coverage reports

**Viewing Coverage Report:**
```bash
open ../../../target/site/jacoco/index.html
```

---

## Prerequisites

- Java 17 must be installed on your system
- Maven must be installed and configured
- All scripts automatically set the Java environment to Java 17

---

## Test Reports Location

After running any test script, reports can be found at:
- **Test Results**: `target/surefire-reports/`
- **Coverage Report**: `target/site/jacoco/index.html` (when using coverage script)

---

## Notes

- All scripts must be run from the `src/test/automation_scripts` directory
- Scripts automatically navigate to the project root
- Java 17 is set temporarily for the script execution only
- To make scripts executable: `chmod +x *.sh`

---

## Troubleshooting

If you encounter Java version issues:
1. Verify Java 17 is installed: `/usr/libexec/java_home -V`
2. Check the script is executable: `ls -l *.sh`
3. Ensure you're in the correct directory

For test failures:
1. Check the detailed test reports in `target/surefire-reports/`
2. Review the console output for specific error messages
3. Ensure all dependencies are properly installed: `mvn clean install`

---

**Author:** Physiwell Maume  
**Project:** LIAR Dataset Engineering - Masters
