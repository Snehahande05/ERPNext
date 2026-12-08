# ERPNext – Software Testing & Quality Assurance (STQA) Automation Framework

A complete, beginner-friendly Software Testing and Quality Assurance (STQA) automation framework for **ERPNext**, built for a B.Tech Computer Science final examination project.

---

## 1. Project Overview & Application Under Test

- **Application Under Test (AUT):** ERPNext Demo
- **Primary Assigned URL:** `https://demo.erpnext.com/` *(currently returning HTTP 502 Bad Gateway during testing)*
- **Active Official Alternative Demo:** `https://erpnext-demo.frappe.cloud/` *(verified HTTP 200 OK; used for live test execution)*
- **Note on Credentials:** No credentials are hardcoded or invented. Authenticated tests (`TC02`, `TC04`, `TC05`, `TC06`) read `ERPNEXT_EMAIL` and `ERPNEXT_PASSWORD` from environment variables and gracefully skip (`SkipException`) when not provided.

---

## 2. Tools & Technologies Used

| Category | Tool / Technology | Purpose |
|---|---|---|
| Core Automation | Java 21, Selenium WebDriver 4, Maven, TestNG | Automated UI testing using Page Object Model (POM) |
| Reporting & Logging | Extent Reports 5, Log4j2, WebDriverManager | HTML test reports, structured logs, automatic failure screenshots |
| E2E JavaScript Testing | Cypress 13, Node.js, npm | Independent end-to-end login page verification |
| Performance Testing | Apache JMeter 5.6.3 | Conservative load testing (1, 2, and 5 virtual users) |
| CI/CD | Jenkins (`Jenkinsfile`) | Declarative pipeline for build, test, and artifact archiving |
| Documentation | Excel (`.xlsx`), Markdown | Test Cases, Defect Report, and Requirements Traceability Matrix |

---

## 3. Project Structure

```text
ERPNext/
├── src/
│   ├── main/java/
│   │   ├── pages/           # Page Object classes (LoginPage, DashboardPage, CustomerPage, ItemPage, SalesOrderPage)
│   │   └── utilities/       # ConfigReader, DriverFactory, ExtentManager, ScreenshotUtil
│   ├── main/resources/      # config.properties, log4j2.xml
│   └── test/java/
│       ├── base/            # BaseTest (WebDriver setup/teardown)
│       ├── listeners/       # TestListener (Extent Reports + failure screenshots)
│       └── tests/           # ERPNextTests (TC01 - TC06)
├── cypress/
│   └── e2e/                 # erpnext_login.cy.js
├── jmeter/                  # LoadTest_1.jmx, LoadTest_2.jmx, LoadTest_3.jmx
├── documentation/           # Test_Cases.xlsx, Defect_Report.xlsx, Traceability_Matrix.xlsx
├── logs/                    # automation.log
├── screenshots/             # Failure screenshots
├── test-output/             # ExtentReport.html
├── pom.xml
├── testng.xml
├── package.json
├── cypress.config.js
├── Jenkinsfile
└── README.md
```

---

## 4. How to Run Tests

### A. Selenium + TestNG (Maven)
```bash
# Run without demo credentials (TC01 & TC03 pass; TC02, TC04-TC06 skip gracefully)
mvn clean test

# Run with authorized demo credentials
export ERPNEXT_EMAIL="your-demo-email"
export ERPNEXT_PASSWORD="your-demo-password"
mvn clean test
```
- **HTML Report:** `test-output/ExtentReport.html`
- **Logs:** `logs/automation.log`
- **Failure Screenshots:** `screenshots/`

### B. Cypress E2E Test
```bash
npm install
npx cypress install
npm run test:cypress
```

### C. Apache JMeter Load Tests
```bash
jmeter -n -t jmeter/LoadTest_1.jmx -l jmeter/results_load1.csv
jmeter -n -t jmeter/LoadTest_2.jmx -l jmeter/results_load2.csv
jmeter -n -t jmeter/LoadTest_3.jmx -l jmeter/results_load3.csv
```
*(Note: JMeter is not pre-installed in the local environment; `.jmx` plans are validated XML ready for JMeter 5.6.3+.)*

### D. Jenkins CI/CD Pipeline
1. Create a new **Pipeline** job in Jenkins.
2. Under **Pipeline**, select **Pipeline script from SCM** -> **Git**, and point to your GitHub repository.
3. Ensure **Maven 3** and **JDK 21** are configured in Jenkins Global Tool Configuration.
4. Click **Build Now** to execute Checkout, Build & Compile, Execute Selenium Tests, and Archive Artifacts (`test-output/**`, `logs/**`, `screenshots/**`).

---

## 5. Key STQA Concepts (Exam Reference)

- **STQA (Software Testing & Quality Assurance):** Systematic process of verifying that software meets requirements and is free of defects.
- **Selenium WebDriver:** Browser automation library that interacts with web elements like a real user.
- **Page Object Model (POM):** Design pattern that separates page locators/actions from test logic for maintainability.
- **TestNG:** Testing framework supporting annotations (`@Test`, `@BeforeMethod`), assertions, listeners, and XML suites.
- **Maven:** Build and dependency management tool (`pom.xml`).
- **Extent Reports:** Rich HTML reporting library for test execution status, timestamps, and screenshots.
- **RTM (Requirements Traceability Matrix):** Table mapping requirements to test cases and execution results to ensure coverage.
- **CI/CD & Jenkins:** Continuous Integration / Continuous Delivery automates building, testing, and archiving on every code change.

---

## 6. Known Limitations

1. `https://demo.erpnext.com/` returned HTTP 502 Bad Gateway; `https://erpnext-demo.frappe.cloud/` was used as the active official alternative.
2. Public ERPNext demos do not expose unrestricted admin credentials, so authenticated module tests (`TC02`, `TC04`, `TC05`, `TC06`) are skipped when `ERPNEXT_EMAIL` / `ERPNEXT_PASSWORD` are not set.
3. Apache JMeter CLI is not installed on this macOS machine; `.jmx` plans are provided and XML-validated.
4. Jenkins execution was not run locally because no Jenkins server is configured.

Jenkins Poll SCM integration test
