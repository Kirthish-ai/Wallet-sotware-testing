# Testing Framework - Complete File Index

This document provides a complete index of all files created in the testing framework.

---

## 📦 Selenium POM Framework Files

### Java Source Files - Page Objects
| File | Purpose | Lines |
|------|---------|-------|
| `selenium-pom/src/main/java/com/expensetracker/pages/BasePage.java` | Base page with reusable methods | ~120 |
| `selenium-pom/src/main/java/com/expensetracker/pages/LoginPage.java` | Login page object | ~100 |
| `selenium-pom/src/main/java/com/expensetracker/pages/RegisterPage.java` | Registration page object | ~120 |
| `selenium-pom/src/main/java/com/expensetracker/pages/DashboardPage.java` | Dashboard page object | ~140 |
| `selenium-pom/src/main/java/com/expensetracker/pages/AddExpensePage.java` | Add expense page object | ~160 |
| `selenium-pom/src/main/java/com/expensetracker/pages/ExpenseListPage.java` | Expense list page object | ~180 |
| `selenium-pom/src/main/java/com/expensetracker/pages/UpdateExpensePage.java` | Update expense page object | ~150 |

### Java Source Files - Utilities
| File | Purpose | Lines |
|------|---------|-------|
| `selenium-pom/src/main/java/com/expensetracker/utils/DriverManager.java` | WebDriver management | ~100 |
| `selenium-pom/src/main/java/com/expensetracker/utils/ScreenshotUtil.java` | Screenshot utilities | ~80 |
| `selenium-pom/src/main/java/com/expensetracker/utils/ExtentManager.java` | Report management | ~90 |

### Java Test Files
| File | Purpose | Lines |
|------|---------|-------|
| `selenium-pom/src/test/java/com/expensetracker/tests/BaseTest.java` | Base test class | ~130 |
| `selenium-pom/src/test/java/com/expensetracker/tests/ExpenseTrackerTests.java` | 6 test scenarios | ~300 |

### Configuration Files
| File | Purpose |
|------|---------|
| `selenium-pom/pom.xml` | Maven dependencies and configuration |
| `selenium-pom/testng.xml` | TestNG suite configuration |
| `selenium-pom/src/test/resources/log4j2.xml` | Logging configuration |

### Generated Artifacts (Runtime)
| Directory | Contents |
|-----------|----------|
| `selenium-pom/reports/` | Extent HTML reports |
| `selenium-pom/screenshots/` | Test screenshots (pass/fail) |
| `selenium-pom/logs/` | automation.log file |
| `selenium-pom/target/` | Compiled classes, test results |

---

## 🌳 Cypress Framework Files

### JavaScript Test Files
| File | Purpose | Lines |
|------|---------|-------|
| `cypress/cypress/e2e/expense-tracker.cy.js` | Complete E2E journey test | ~200 |

### Support Files
| File | Purpose | Lines |
|------|---------|-------|
| `cypress/cypress/support/commands.js` | Custom Cypress commands | ~50 |
| `cypress/cypress/support/e2e.js` | Global setup/teardown | ~20 |

### Configuration Files
| File | Purpose |
|------|---------|
| `cypress/cypress.config.js` | Cypress configuration |
| `cypress/package.json` | Node.js dependencies |

### Generated Artifacts (Runtime)
| Directory | Contents |
|-----------|----------|
| `cypress/cypress/screenshots/` | Test screenshots |
| `cypress/cypress/videos/` | Test execution videos |
| `cypress/cypress/reports/` | Mochawesome HTML reports |

---

## ⚡ JMeter Load Testing Files

### Test Plans
| File | Purpose | Scenarios |
|------|---------|-----------|
| `jmeter/ExpenseTracker_LoadTest.jmx` | Complete load test plan | 3 scenarios |

### Documentation
| File | Purpose |
|------|---------|
| `jmeter/README.md` | JMeter usage guide |

### Generated Artifacts (Runtime)
| Directory | Contents |
|-----------|----------|
| `jmeter/results/` | JTL files, HTML reports |

---

## 📄 Documentation Files

### Main Documentation
| File | Purpose | Pages |
|------|---------|-------|
| `testing-framework/README.md` | Complete framework guide | ~15 |
| `testing-framework/QUICK_START.md` | 5-minute setup guide | ~8 |
| `testing-framework/TROUBLESHOOTING.md` | Problem-solving guide | ~10 |
| `testing-framework/FILE_INDEX.md` | This file | ~5 |

### Project Documentation
| File | Purpose | Pages |
|------|---------|-------|
| `TESTING_FRAMEWORK_SUMMARY.md` | Complete deliverables summary | ~20 |

---

## 🐛 Defect & Tracking Files

### Defect Documentation
| File | Purpose | Defects |
|------|---------|---------|
| `testing-framework/defects/Defect_Report_Template.md` | Sample defect report | 3 defects |

### Traceability
| File | Purpose | Coverage |
|------|---------|----------|
| `testing-framework/reports/Traceability_Matrix.md` | Requirements to tests mapping | 10 requirements, 22 tests |

---

## 🔄 CI/CD Files

### Jenkins Pipeline
| File | Purpose | Stages |
|------|---------|--------|
| `testing-framework/jenkins/Jenkinsfile` | Complete CI/CD pipeline | 7 stages |

---

## 🚀 Automation Scripts

### Execution Scripts
| File | Purpose |
|------|---------|
| `testing-framework/RUN_ALL_TESTS.sh` | Automated test runner (Selenium + Cypress + JMeter) |

---

## 📊 Statistics Summary

### File Count by Type
| Type | Count | Purpose |
|------|-------|---------|
| Java Files | 10 | Page objects, utilities, tests |
| JavaScript Files | 3 | Cypress tests and support |
| XML Files | 3 | Maven, TestNG, Log4j config |
| JMX Files | 1 | JMeter test plan |
| Markdown Files | 7 | Documentation |
| JSON Files | 2 | Package configs |
| Shell Scripts | 1 | Test automation |
| **Total** | **27+** | **Complete framework** |

### Lines of Code
| Category | Approximate Lines |
|----------|------------------|
| Java Code | ~1,800 |
| JavaScript Code | ~270 |
| XML/Config | ~700 |
| Documentation | ~3,000 |
| **Total** | **~5,770** |

---

## 🗂️ Directory Structure

```
testing-framework/
│
├── selenium-pom/                                    [Selenium Framework]
│   ├── src/
│   │   ├── main/java/com/expensetracker/
│   │   │   ├── pages/
│   │   │   │   ├── BasePage.java                   ← Base page class
│   │   │   │   ├── LoginPage.java                  ← Login POM
│   │   │   │   ├── RegisterPage.java               ← Register POM
│   │   │   │   ├── DashboardPage.java              ← Dashboard POM
│   │   │   │   ├── AddExpensePage.java             ← Add expense POM
│   │   │   │   ├── ExpenseListPage.java            ← List expenses POM
│   │   │   │   └── UpdateExpensePage.java          ← Update expense POM
│   │   │   └── utils/
│   │   │       ├── DriverManager.java              ← WebDriver manager
│   │   │       ├── ScreenshotUtil.java             ← Screenshot utility
│   │   │       └── ExtentManager.java              ← Report manager
│   │   └── test/
│   │       ├── java/com/expensetracker/tests/
│   │       │   ├── BaseTest.java                   ← Base test class
│   │       │   └── ExpenseTrackerTests.java        ← 6 test scenarios
│   │       └── resources/
│   │           └── log4j2.xml                      ← Logging config
│   ├── screenshots/                                 [Generated at runtime]
│   ├── logs/                                        [Generated at runtime]
│   ├── reports/                                     [Generated at runtime]
│   ├── pom.xml                                      ← Maven config
│   └── testng.xml                                   ← TestNG config
│
├── cypress/                                         [Cypress Framework]
│   ├── cypress/
│   │   ├── e2e/
│   │   │   └── expense-tracker.cy.js               ← E2E test
│   │   ├── support/
│   │   │   ├── commands.js                         ← Custom commands
│   │   │   └── e2e.js                             ← Global setup
│   │   ├── screenshots/                            [Generated at runtime]
│   │   ├── videos/                                 [Generated at runtime]
│   │   └── reports/                                [Generated at runtime]
│   ├── cypress.config.js                           ← Cypress config
│   └── package.json                                ← Node dependencies
│
├── jmeter/                                          [JMeter Framework]
│   ├── ExpenseTracker_LoadTest.jmx                 ← 3 load scenarios
│   ├── results/                                     [Generated at runtime]
│   └── README.md                                    ← JMeter guide
│
├── defects/                                         [Defect Tracking]
│   └── Defect_Report_Template.md                   ← 3 sample defects
│
├── reports/                                         [Test Reports]
│   └── Traceability_Matrix.md                      ← RTM (100% coverage)
│
├── jenkins/                                         [CI/CD]
│   └── Jenkinsfile                                  ← Jenkins pipeline
│
├── README.md                                        ← Main documentation
├── QUICK_START.md                                   ← Quick setup guide
├── TROUBLESHOOTING.md                               ← Problem solving
├── FILE_INDEX.md                                    ← This file
└── RUN_ALL_TESTS.sh                                ← Automated runner
```

---

## 🎯 Key Files for Different Tasks

### To Run Tests
- `RUN_ALL_TESTS.sh` - Run everything automatically
- `selenium-pom/testng.xml` - TestNG suite file
- `cypress/package.json` - NPM scripts

### To View Reports
- `selenium-pom/reports/ExtentReport_*.html` - Selenium results
- `cypress/cypress/reports/mochawesome.html` - Cypress results
- `jmeter/results/html-report/index.html` - JMeter results

### To Understand Framework
- `README.md` - Complete guide
- `QUICK_START.md` - Fast setup
- `TESTING_FRAMEWORK_SUMMARY.md` - Detailed summary

### To Debug Issues
- `TROUBLESHOOTING.md` - Solutions guide
- `selenium-pom/logs/automation.log` - Selenium logs
- `server.log` / `client.log` - Application logs

### For Documentation
- `reports/Traceability_Matrix.md` - Test coverage
- `defects/Defect_Report_Template.md` - Defect tracking

### For CI/CD
- `jenkins/Jenkinsfile` - Pipeline script

---

## 📝 Configuration Summary

### Maven Dependencies (pom.xml)
- Selenium WebDriver 4.15.0
- TestNG 7.8.0
- Extent Reports 5.1.1
- Log4j2 2.20.0
- WebDriverManager 5.6.0
- Apache Commons IO 2.13.0

### Node.js Dependencies (package.json)
- Cypress 13.6.0
- Mochawesome 7.1.3
- Mochawesome Merge 4.3.0
- Mochawesome Report Generator 6.2.0

### Browser Support
- Chrome (Primary - WebDriverManager)
- Firefox (Supported - WebDriverManager)
- Edge (Supported - WebDriverManager)

---

## 🔄 Runtime Generated Files

These files/directories are created when tests run:

### Selenium
- `selenium-pom/target/` - Compiled classes
- `selenium-pom/reports/ExtentReport_*.html` - Test reports
- `selenium-pom/screenshots/*.png` - Screenshots
- `selenium-pom/logs/automation.log` - Logs
- `selenium-pom/target/surefire-reports/` - TestNG reports

### Cypress
- `cypress/cypress/screenshots/*.png` - Screenshots
- `cypress/cypress/videos/*.mp4` - Videos
- `cypress/cypress/reports/mochawesome.html` - Reports
- `cypress/node_modules/` - Dependencies

### JMeter
- `jmeter/results/*.jtl` - Raw results
- `jmeter/results/html-report/` - HTML dashboard
- `jmeter/jmeter.log` - JMeter logs

### Application
- `server.log` - Backend logs
- `client.log` - Frontend logs
- `backend.pid` - Backend process ID
- `frontend.pid` - Frontend process ID

---

## 📋 Usage Reference

### Quick Commands

**Run Selenium:**
```bash
cd testing-framework/selenium-pom
mvn clean test
```

**Run Cypress:**
```bash
cd testing-framework/cypress
npm run test
```

**Run JMeter:**
```bash
cd testing-framework/jmeter
jmeter -n -t ExpenseTracker_LoadTest.jmx -l results/results.jtl -e -o results/html-report
```

**Run All:**
```bash
cd testing-framework
./RUN_ALL_TESTS.sh
```

---

## ✅ Verification Checklist

After cloning/setup, verify these files exist:

**Core Framework Files:**
- [ ] `selenium-pom/pom.xml`
- [ ] `cypress/cypress.config.js`
- [ ] `jmeter/ExpenseTracker_LoadTest.jmx`

**Page Objects (7 files):**
- [ ] All 7 page objects in `selenium-pom/src/main/java/.../pages/`

**Test Files:**
- [ ] `selenium-pom/src/test/java/.../tests/ExpenseTrackerTests.java`
- [ ] `cypress/cypress/e2e/expense-tracker.cy.js`

**Documentation (7 files):**
- [ ] `README.md`
- [ ] `QUICK_START.md`
- [ ] `TROUBLESHOOTING.md`
- [ ] `Traceability_Matrix.md`
- [ ] `Defect_Report_Template.md`
- [ ] `jmeter/README.md`
- [ ] `FILE_INDEX.md`

**CI/CD:**
- [ ] `jenkins/Jenkinsfile`

**Automation:**
- [ ] `RUN_ALL_TESTS.sh`

---

## 📞 File-Specific Help

| Need help with... | Check this file |
|------------------|----------------|
| Setting up | `QUICK_START.md` |
| Running tests | `README.md` |
| Fixing errors | `TROUBLESHOOTING.md` |
| Understanding structure | `FILE_INDEX.md` (this file) |
| Test coverage | `Traceability_Matrix.md` |
| Defects | `Defect_Report_Template.md` |
| JMeter | `jmeter/README.md` |
| Complete summary | `TESTING_FRAMEWORK_SUMMARY.md` |

---

**All files are ready to use - follow QUICK_START.md to begin!**
