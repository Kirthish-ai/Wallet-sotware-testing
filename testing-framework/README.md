# Expense Tracker - Comprehensive Testing Framework

This repository contains a complete testing framework for the Expense Tracker application, including functional automation, E2E testing, load testing, reporting, and CI/CD integration.

## 📋 Table of Contents
- [Overview](#overview)
- [Testing Framework Components](#testing-framework-components)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Running Tests](#running-tests)
- [Reports](#reports)
- [Project Structure](#project-structure)
- [Test Scenarios](#test-scenarios)

---

## 🎯 Overview

This testing framework provides comprehensive test coverage for the Expense Tracker application with:

- ✅ **6 Critical Selenium Test Scenarios** using Page Object Model (POM)
- ✅ **1 Complete Cypress E2E Test** covering full user journey
- ✅ **3 JMeter Load Test Scenarios** for performance testing
- ✅ **Extent Reports** with screenshots and detailed logging
- ✅ **Defect Tracking** with detailed defect reports
- ✅ **Traceability Matrix** linking requirements to test cases
- ✅ **Jenkins CI/CD Pipeline** for automated test execution

---

## 🛠️ Testing Framework Components

### 1. Selenium POM Framework
- **Location:** `selenium-pom/`
- **Technology:** Java 11, Selenium 4.15.0, TestNG, Maven
- **Pattern:** Page Object Model (POM)
- **Features:**
  - Reusable page objects for all application pages
  - Extent Reports with screenshots
  - Log4j2 logging
  - WebDriverManager for browser driver management
  - Parameterized browser execution

### 2. Cypress E2E Tests
- **Location:** `cypress/`
- **Technology:** Cypress 13.6.0, JavaScript, Node.js
- **Features:**
  - Complete user journey testing
  - Automatic screenshots and videos
  - Mochawesome HTML reports
  - Custom commands for reusability

### 3. JMeter Load Tests
- **Location:** `jmeter/`
- **Technology:** Apache JMeter 5.6.2
- **Scenarios:**
  - User Registration Load Test (10 users, 5 loops)
  - User Login Load Test (20 users, 10 loops)
  - Add Expense Load Test (15 users, 5 loops)

### 4. Test Documentation
- **Defect Report:** `defects/Defect_Report_Template.md`
- **Traceability Matrix:** `reports/Traceability_Matrix.md`

### 5. CI/CD Pipeline
- **Jenkins Pipeline:** `jenkins/Jenkinsfile`
- **Features:** Automated build, test execution, reporting, and notifications

---

## 📦 Prerequisites

### Required Software

1. **Java Development Kit (JDK)**
   ```bash
   java -version  # Should be 11 or higher
   ```

2. **Maven**
   ```bash
   mvn -version  # Should be 3.6+
   ```

3. **Node.js and NPM**
   ```bash
   node --version  # Should be 16+
   npm --version   # Should be 8+
   ```

4. **Apache JMeter**
   - Download from: https://jmeter.apache.org/download_jmeter.cgi
   - Add to PATH environment variable

5. **Browsers**
   - Chrome (latest version)
   - Firefox (optional)
   - Edge (optional)

### Application Setup

1. **Start Backend Server:**
   ```bash
   cd /path/to/Wallet-sotware-testing
   npm install
   npm start  # Runs on http://localhost:5000
   ```

2. **Start Frontend Application:**
   ```bash
   cd /path/to/Wallet-sotware-testing/client
   npm install
   npm start  # Runs on http://localhost:3000
   ```

---

## 🚀 Setup Instructions

### 1. Selenium Setup

```bash
cd testing-framework/selenium-pom

# Install Maven dependencies
mvn clean install

# Verify setup
mvn test -DskipTests
```

### 2. Cypress Setup

```bash
cd testing-framework/cypress

# Install Node dependencies
npm install

# Verify Cypress installation
npx cypress verify
```

### 3. JMeter Setup

```bash
# Verify JMeter is in PATH
jmeter -v

# Navigate to JMeter directory
cd testing-framework/jmeter
```

---

## ▶️ Running Tests

### Selenium Tests

**Run all tests:**
```bash
cd selenium-pom
mvn clean test
```

**Run specific test class:**
```bash
mvn test -Dtest=ExpenseTrackerTests
```

**Run with specific browser:**
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
```

**Run from TestNG XML:**
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Cypress Tests

**Interactive Mode (Cypress Test Runner):**
```bash
cd cypress
npm run cypress:open
```

**Headless Mode (Command Line):**
```bash
npm run test
```

**Specific browser:**
```bash
npm run test:chrome
```

### JMeter Load Tests

**GUI Mode (for test development):**
```bash
cd jmeter
jmeter -t ExpenseTracker_LoadTest.jmx
```

**Non-GUI Mode (for execution):**
```bash
jmeter -n -t ExpenseTracker_LoadTest.jmx \
       -l results/results.jtl \
       -e -o results/html-report
```

---

## 📊 Reports

### Selenium Reports

1. **Extent Reports:**
   - Location: `selenium-pom/reports/ExtentReport_[timestamp].html`
   - Features: Detailed test results, screenshots, logs, charts

2. **TestNG Reports:**
   - Location: `selenium-pom/target/surefire-reports/`
   - Files: XML and HTML reports

3. **Screenshots:**
   - Location: `selenium-pom/screenshots/`
   - Captured on both pass and fail

4. **Logs:**
   - Location: `selenium-pom/logs/automation.log`
   - Detailed execution logs

### Cypress Reports

1. **Mochawesome HTML Report:**
   - Location: `cypress/cypress/reports/mochawesome.html`
   - Features: Interactive HTML report with charts

2. **Screenshots:**
   - Location: `cypress/cypress/screenshots/`
   - Automatically captured on test steps

3. **Videos:**
   - Location: `cypress/cypress/videos/`
   - Full test execution recording

### JMeter Reports

1. **HTML Dashboard:**
   - Location: `jmeter/results/html-report/index.html`
   - Features: Statistics, graphs, response times

2. **JTL Results:**
   - Location: `jmeter/results/results.jtl`
   - Raw test results data

---

## 📁 Project Structure

```
testing-framework/
│
├── selenium-pom/                      # Selenium Test Framework
│   ├── src/
│   │   ├── main/java/
│   │   │   └── com/expensetracker/
│   │   │       ├── pages/            # Page Object Models
│   │   │       │   ├── BasePage.java
│   │   │       │   ├── LoginPage.java
│   │   │       │   ├── RegisterPage.java
│   │   │       │   ├── DashboardPage.java
│   │   │       │   ├── AddExpensePage.java
│   │   │       │   ├── ExpenseListPage.java
│   │   │       │   └── UpdateExpensePage.java
│   │   │       └── utils/            # Utility Classes
│   │   │           ├── DriverManager.java
│   │   │           ├── ScreenshotUtil.java
│   │   │           └── ExtentManager.java
│   │   └── test/java/
│   │       └── com/expensetracker/tests/
│   │           ├── BaseTest.java
│   │           └── ExpenseTrackerTests.java
│   ├── screenshots/                  # Test Screenshots
│   ├── logs/                         # Execution Logs
│   ├── reports/                      # Extent Reports
│   ├── pom.xml                       # Maven Configuration
│   └── testng.xml                    # TestNG Suite Configuration
│
├── cypress/                          # Cypress Test Framework
│   ├── cypress/
│   │   ├── e2e/                     # E2E Test Specs
│   │   │   └── expense-tracker.cy.js
│   │   ├── fixtures/                # Test Data
│   │   ├── support/                 # Support Files
│   │   │   ├── commands.js          # Custom Commands
│   │   │   └── e2e.js              # Global Configuration
│   │   ├── screenshots/             # Test Screenshots
│   │   ├── videos/                  # Test Videos
│   │   └── reports/                 # Mochawesome Reports
│   ├── cypress.config.js            # Cypress Configuration
│   └── package.json                 # Node Dependencies
│
├── jmeter/                          # JMeter Load Tests
│   ├── ExpenseTracker_LoadTest.jmx  # JMeter Test Plan
│   └── results/                     # Test Results
│
├── defects/                         # Defect Documentation
│   └── Defect_Report_Template.md
│
├── reports/                         # Test Reports
│   └── Traceability_Matrix.md
│
├── jenkins/                         # CI/CD Configuration
│   └── Jenkinsfile                  # Jenkins Pipeline Script
│
└── README.md                        # This File
```

---

## 🧪 Test Scenarios

### Selenium - 6 Critical Scenarios

1. **User Registration (TC-001)**
   - Verify new user can register with valid credentials
   - Validates: Username, Email, Password fields
   - Expected: Success message, user created

2. **User Login with Valid Credentials (TC-003)**
   - Verify authentication with pre-configured user
   - Credentials: kirthishshetty@gmail.com / Kir@9560
   - Expected: Redirect to dashboard, JWT token generated

3. **Add New Expense (TC-006)**
   - Verify expense creation with all required fields
   - Fields: Title, Amount, Category, Date, Description
   - Expected: Expense saved, success message

4. **View Dashboard Statistics (TC-009)**
   - Verify dashboard displays expense statistics
   - Elements: Total expenses, expense count, stat cards
   - Expected: All statistics displayed correctly

5. **Update Existing Expense (TC-012)**
   - Verify expense can be edited
   - Operations: Edit expense details, save changes
   - Expected: Changes persisted, success message

6. **Delete Expense (TC-014)**
   - Verify expense can be deleted
   - Operations: Click delete, confirm deletion
   - Expected: Expense removed, list updated

### Cypress - 1 Complete E2E Scenario

**Complete User Journey (End-to-End)**
- Login → Add Expense → View Dashboard → Update Expense → Delete Expense → Logout
- Validates entire application workflow
- Includes screenshots at each step
- Video recording of complete journey

### JMeter - 3 Load Test Scenarios

1. **User Registration Load Test**
   - Concurrent Users: 10
   - Loop Count: 5
   - Total Requests: 50
   - Validates: Registration API performance

2. **User Login Load Test**
   - Concurrent Users: 20
   - Loop Count: 10
   - Total Requests: 200
   - Validates: Authentication API performance

3. **Add Expense Load Test**
   - Concurrent Users: 15
   - Loop Count: 5
   - Total Requests: 75
   - Validates: Expense creation under load

---

## 📈 Traceability Matrix

The Requirements Traceability Matrix (RTM) maps all requirements to test cases:
- **Location:** `reports/Traceability_Matrix.md`
- **Coverage:** 10 Requirements, 22 Test Cases
- **Status:** 100% requirement coverage

---

## 🐛 Defect Tracking

Detailed defect reports with:
- Defect ID, Severity, Priority
- Steps to reproduce
- Expected vs Actual results
- Screenshots and logs
- **Location:** `defects/Defect_Report_Template.md`

---

## 🔄 Jenkins CI/CD Pipeline

### Pipeline Features
- Automated test execution on code commit
- Parallel test execution support
- Browser parameterization
- HTML report publishing
- Email notifications
- Artifact archiving

### Setup Jenkins Job

1. **Create new Pipeline Job**
2. **Configure SCM:**
   - Repository URL: `https://github.com/Kirthish-ai/Wallet-sotware-testing.git`
   - Script Path: `testing-framework/jenkins/Jenkinsfile`
3. **Build with Parameters:**
   - TEST_SUITE: all/selenium/cypress/jmeter
   - BROWSER: chrome/firefox/edge
   - BASE_URL: http://localhost:3000

---

## 🎯 Best Practices

1. **Page Object Model (POM):**
   - Separate page classes for maintainability
   - Reusable methods and elements
   - Single responsibility principle

2. **Test Independence:**
   - Each test can run independently
   - No dependencies between tests
   - Setup and teardown in each test

3. **Wait Strategies:**
   - Explicit waits over implicit waits
   - WebDriverWait for dynamic elements
   - Page load verification

4. **Reporting:**
   - Screenshots on pass and fail
   - Detailed logging at each step
   - Consolidated HTML reports

5. **Code Quality:**
   - Proper exception handling
   - Clean code principles
   - Meaningful test names

---

## 🤝 Contributing

For improvements or bug fixes:
1. Create feature branch
2. Make changes with proper tests
3. Submit pull request with description

---

## 📧 Contact

For questions or support:
- **Project:** Expense Tracker Testing Framework
- **Team:** Automation Team
- **Email:** automation@example.com

---

## 📄 License

This testing framework is part of the Expense Tracker project.

---

**Happy Testing! 🚀**
