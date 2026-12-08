# ERPNext – Software Testing & Quality Assurance (STQA) Automation Framework

## 1. Project Overview

This project is an automated Software Testing and Quality Assurance framework for the ERPNext Demo application.

It combines UI automation, functional testing, performance-test planning, test documentation, and Continuous Integration using industry-standard tools.

**Application Under Test (AUT):**
- Original assigned URL: https://demo.erpnext.com/
- Alternative demo URL used: https://erpnext-demo.frappe.cloud/login

The originally assigned demo URL returned an HTTP 502 availability error during testing. Therefore, the alternative ERPNext demo environment was used for automation.

## 2. Objectives

- Automate ERPNext login and application workflows.
- Implement Selenium WebDriver using the Page Object Model (POM).
- Execute automated tests using TestNG and Maven.
- Perform browser-based testing using Cypress.
- Prepare performance-testing scenarios using Apache JMeter.
- Maintain test cases, defect reports, and traceability documentation.
- Automate build and test execution through Jenkins.
- Extend the pipeline with a deployment stage when an authorized deployment target is configured.

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver 4 | Browser automation |
| TestNG | Test execution |
| Maven | Build and dependency management |
| Page Object Model | Test framework design |
| Cypress 13.17.0 | Browser-based testing |
| Node.js and npm | Cypress environment |
| Apache JMeter 5.6.3 | Performance-test planning |
| Jenkins | CI pipeline automation |
| Extent Reports | HTML test reporting |
| Log4j2 | Logging |
| Excel | Test documentation |
| Git and GitHub | Version control |

## 4. Project Structure

```text
ERPNext/
│
├── src/
│   ├── main/
│   └── test/
│
├── cypress/
│   ├── e2e/
│   └── videos/
│
├── jmeter/
│   ├── LoadTest_1.jmx
│   ├── LoadTest_2.jmx
│   └── LoadTest_3.jmx
│
├── documentation/
│   ├── Test_Cases.xlsx
│   ├── Defect_Report.xlsx
│   └── Traceability_Matrix.xlsx
│
├── logs/
├── screenshots/
├── test-output/
│   └── ExtentReport.html
│
├── pom.xml
├── testng.xml
├── package.json
├── cypress.config.js
├── Jenkinsfile
└── README.md
```

## 5. Selenium Automation

The Selenium framework uses:
- Page Object Model (POM)
- Selenium WebDriver
- TestNG
- Maven
- Extent Reports
- Log4j2

### Test scenarios

| Test ID | Scenario | Last confirmed status |
|---|---|---|
| TC01 | Verify login page loads | PASS |
| TC02 | Verify valid login | SKIPPED |
| TC03 | Verify invalid login | PASS |
| TC04 | Verify Customer module | SKIPPED |
| TC05 | Verify Item module | SKIPPED |
| TC06 | Verify Sales Order module | SKIPPED |

### Execution

Run the project from the root directory:

```bash
mvn clean test
```

For authenticated test scenarios, configure your own authorized demo credentials:

```bash
export ERPNEXT_EMAIL="your-demo-email"
export ERPNEXT_PASSWORD="your-demo-password"
mvn clean test
```

Credentials are supplied through environment variables and should not be committed to GitHub.

**Last confirmed Selenium result:** 6 tests, 2 passed, 4 skipped, 0 failures, 0 errors. The authenticated scenarios were skipped because credentials were not configured.

## 6. Cypress Testing

Cypress is used for browser-based login testing.

### Run Cypress

```bash
npm install
npx cypress install
npm run test:cypress
```

**Last confirmed Cypress result:**
- Tests passed: 1
- Tests failed: 0
- Video recording generated: `cypress/videos/erpnext_login.cy.js.mp4`

## 7. Performance Testing – Apache JMeter

Three JMeter test plans have been created:

| Test plan | Virtual users | Ramp-up |
|---|---:|---:|
| LoadTest_1.jmx | 1 | 1 second |
| LoadTest_2.jmx | 2 | 2 seconds |
| LoadTest_3.jmx | 5 | 5 seconds |

Each plan contains an HTTP GET request to the ERPNext login page, response-code assertions, and reporting listeners.

### Validation status

- Apache JMeter 5.6.3 installed and verified.
- All three JMeter plans passed XML validation.
- Actual load-test execution is pending.

**Important:** Execute load tests only against an environment for which you have permission. Do not run load tests against a shared public demo without authorization.

## 8. Test Documentation

The `documentation/` folder contains:

- `Test_Cases.xlsx` – Functional and automation test cases.
- `Defect_Report.xlsx` – Defect documentation.
- `Traceability_Matrix.xlsx` – Requirement-to-test mapping.

DEF-01 documents the HTTP 502 availability issue encountered on the originally assigned demo URL. It is classified as an environment/availability issue, not a confirmed application defect.

## 9. Jenkins Continuous Integration

A Jenkins pipeline is configured using the repository's `Jenkinsfile`.

### Pipeline activities

1. Checkout source code from GitHub.
2. Compile the Maven project.
3. Execute TestNG tests.
4. Publish JUnit test results.
5. Archive automation logs and Extent Reports.

### Jenkins configuration

- Job: `ERPNext-STQA-Pipeline`
- Source: GitHub repository
- Branch: `main`
- Trigger: Poll SCM every five minutes
- JDK: Java 21
- Maven: Maven 3

### Last confirmed Jenkins execution

**Build #3: SUCCESS**

- 6 tests
- 2 passed
- 4 skipped
- 0 failed
- JUnit test results recorded
- Automation logs and Extent Report archived

The Jenkins pipeline has demonstrated automated CI execution through GitHub source changes.

## 10. Continuous Deployment – Planned Extension

The current verified pipeline performs Continuous Integration. A deployment stage has not yet been verified.

To complete the CD portion, a deployment target must be configured and authorized.

The intended extended workflow is:

```text
GitHub Commit
     |
     v
Jenkins Pipeline
     |
     v
Checkout Source Code
     |
     v
Build with Maven
     |
     v
Run Automated Tests
     |
     v
Publish Test Reports
     |
     v
Quality Gate
     |
     v
Deploy to Authorized Environment
     |
     v
Deployment Verification
```

Deployment should happen only after the required build and test checks pass.

## 11. Known Limitations

1. The originally assigned ERPNext demo URL returned HTTP 502 during testing.
2. Authenticated Selenium tests require valid demo credentials.
3. Four Selenium test scenarios were skipped in the last confirmed run.
4. JMeter test plans have been created and validated, but actual load execution is pending.
5. The Jenkins CI pipeline is verified; the CD deployment stage remains to be implemented and tested.

## 12. Conclusion

This project demonstrates a multi-tool software testing framework combining Selenium, TestNG, Maven, Cypress, JMeter, Excel-based test documentation, and Jenkins.

The Selenium and Cypress test executions have been verified, and Jenkins has successfully automated the build and test workflow.

## 11. Known Limitations

1. The originally assigned URL `https://demo.erpnext.com/` returned HTTP 502 Bad Gateway. The alternative ERPNext demo environment was used.
2. Authenticated Selenium tests require valid demo credentials through `ERPNEXT_EMAIL` and `ERPNEXT_PASSWORD`.
3. Four Selenium scenarios were skipped in the last confirmed execution because credentials were not configured.
4. Apache JMeter 5.6.3 is installed, and all three JMeter plans have been XML-validated. Actual load-test execution is pending authorization and execution.
5. Jenkins CI integration is configured and verified. Build #3 completed successfully with 2 passed, 4 skipped and 0 failed tests.
6. Continuous Deployment is planned but has not yet been implemented or verified.

## 12. Conclusion

This project demonstrates a multi-tool STQA automation framework using Selenium, TestNG, Maven, Cypress, Apache JMeter, Excel-based test documentation, and Jenkins.

The Selenium and Cypress test executions have been verified, and Jenkins has successfully automated the build and testing workflow.

The next extension is to configure an authorized deployment target, implement the Jenkins deployment stage, and verify the complete CI/CD workflow.