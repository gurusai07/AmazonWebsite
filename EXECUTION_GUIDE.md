# Test Execution Commands Reference

## Prerequisites Check

### Verify Java Installation
```bash
java -version
```
Expected: Java 11 or higher

### Verify Maven Installation
```bash
mvn -version
```
Expected: Maven 3.6 or higher

---

## Initial Setup (One Time)

### Clean and Download Playwright Browsers
```bash
cd c:\Users\nanubala.guru.sai\JavaPrac
mvn clean
```
This downloads Chromium, Firefox, and WebKit browsers (~300MB)

### Install All Dependencies
```bash
mvn install
```
Downloads all required JAR files

### Build Project
```bash
mvn build
```

---

## Running Tests

### 1. Run Cucumber Tests (BDD Format)
```bash
mvn test -Dtest=CucumberRunner
```
- Executes: `CucumberRunner.java`
- Scenario: `AmazonShopping.feature`
- Generates: HTML report in `target/cucumber-reports/`

### 2. Run Standalone Test (Direct JUnit)
```bash
mvn test -Dtest=AmazonShoppingTest
```
- Executes: `AmazonShoppingTest.java`
- No feature file needed
- Direct Java test execution

### 3. Run All Tests
```bash
mvn test
```
Runs all test files in the project

### 4. Run Specific Test Class from IDE
- Open `CucumberRunner.java` or `AmazonShoppingTest.java`
- Right-click → Run 'ClassName'
- Or: Right-click → Debug 'ClassName'

### 5. Run Tests with Custom Browser

**Firefox:**
```bash
mvn test -Dbrowser=firefox -Dtest=CucumberRunner
```

**WebKit:**
```bash
mvn test -Dbrowser=webkit -Dtest=CucumberRunner
```

### 6. Run Tests in Headless Mode (No GUI)
```bash
mvn test -Dheadless=true -Dtest=CucumberRunner
```

### 7. Run Tests with Custom Pincode
Edit: `cucumber.properties`
```properties
pincode=500001
city=Bangalore
```

---

## Test Results & Reports

### View Test Results in Console
- Output displayed directly in terminal/console
- Watch for "✓ All assertions passed successfully!"

### Open HTML Report
```bash
# On Windows
start target\cucumber-reports\report.html

# On Mac
open target/cucumber-reports/report.html

# On Linux
xdg-open target/cucumber-reports/report.html
```

### View JSON Report
- Location: `target/cucumber-reports/report.json`
- Use tools like: Allure, ReportPortal, or custom parsers

---

## Development & Debugging

### Run with Maven Surefire Plugin
```bash
mvn clean test -Dtest=CucumberRunner -DforkMode=never
```

### Run with Detailed Logging
```bash
mvn test -X -Dtest=CucumberRunner
```
(-X flag enables debug logging)

### Skip Tests During Build
```bash
mvn clean install -DskipTests
```

### Run Only Current Test (From IDE)
- Right-click on test method → Run

---

## Modifying Tests

### Change Product Names
Edit: `src/test/resources/features/AmazonShopping.feature`
```gherkin
And User searches for "Your Product Here"
```

### Update CSS Selectors
Edit respective file in: `src/test/java/com/automation/pages/`

### Add New Test Scenario
Edit: `src/test/resources/features/AmazonShopping.feature`
```gherkin
Scenario: Your New Scenario
    Given Step 1
    When Step 2
    Then Step 3
```

Then implement steps in: `AmazonShoppingSteps.java`

---

## Troubleshooting Commands

### Clear Maven Cache
```bash
mvn clean
```

### Force Update Dependencies
```bash
mvn clean install -U
```

### Check for Compilation Errors
```bash
mvn compile
```

### View Dependency Tree
```bash
mvn dependency:tree
```

### Download Playwright Browsers Manually
```bash
mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
```

---

## Batch Execution

### Run Tests and Generate Report
```bash
mvn clean test -Dtest=CucumberRunner && start target\cucumber-reports\report.html
```

### Clean, Build, Run Tests
```bash
mvn clean install && mvn test -Dtest=CucumberRunner
```

### Run Tests on Multiple Browsers (Sequential)
```bash
mvn test -Dbrowser=chromium -Dtest=CucumberRunner
mvn test -Dbrowser=firefox -Dtest=CucumberRunner
mvn test -Dbrowser=webkit -Dtest=CucumberRunner
```

---

## IDE Integration

### IntelliJ IDEA

**Run Test:**
1. Open `CucumberRunner.java` or `AmazonShoppingTest.java`
2. Right-click → Run 'ClassName'

**Debug Test:**
1. Set breakpoint (click line number)
2. Right-click → Debug 'ClassName'
3. Use Debug panel to step through code

**Run Feature File:**
1. Open `.feature` file
2. Right-click → Run Feature
3. Requires Cucumber plugin installation

### VS Code

**Run with Terminal:**
```bash
mvn test -Dtest=CucumberRunner
```

**Debug:**
1. Install Debugger for Java extension
2. Set breakpoints
3. Run: F5

### Eclipse

**Run Test:**
1. Right-click project → Run As → Maven test
2. Or: Right-click test class → Run As → JUnit Test

---

## Performance & Optimization

### Run Tests in Parallel (if supported)
```bash
mvn -T 1C test
```
(Uses 1 core per CPU)

### Run with Specific Java Version
```bash
mvn -Djava.version=11 test
```

### Set Custom Timeout
Edit: `cucumber.properties`
```properties
timeout=30000
```

---

## Continuous Integration (CI/CD)

### GitHub Actions
```yaml
- name: Run Tests
  run: mvn clean test -Dtest=CucumberRunner
```

### Jenkins
```groovy
stage('Test') {
    steps {
        sh 'mvn clean test -Dtest=CucumberRunner'
    }
}
```

### GitLab CI
```yaml
test:
  script:
    - mvn clean test -Dtest=CucumberRunner
```

---

## Quick Reference Table

| Task | Command |
|------|---------|
| Setup | `mvn clean install` |
| Run Cucumber | `mvn test -Dtest=CucumberRunner` |
| Run Standalone | `mvn test -Dtest=AmazonShoppingTest` |
| Run with Firefox | `mvn test -Dbrowser=firefox -Dtest=CucumberRunner` |
| Headless Mode | `mvn test -Dheadless=true -Dtest=CucumberRunner` |
| View Report | `start target\cucumber-reports\report.html` |
| Clean Cache | `mvn clean` |
| Force Update | `mvn clean install -U` |
| Skip Tests | `mvn clean install -DskipTests` |

---

## Expected Output

### Successful Test Execution

```
[INFO] -------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] -------------------------------------------------------
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO] -------------------------------------------------------

✓ All assertions passed successfully!
✓ Test completed successfully!
```

### Failed Test Execution

```
[ERROR] -------------------------------------------------------
[ERROR] BUILD FAILURE
[ERROR] -------------------------------------------------------
[ERROR] Tests run: 1, Failures: 1, Errors: 0, Skipped: 0
```

---

## Support

- Check console output for detailed error messages
- Review logs in `target/cucumber-reports/`
- Check `README.md` for detailed documentation
- Check `QUICKSTART.md` for setup help

---

**Last Updated:** March 2026
