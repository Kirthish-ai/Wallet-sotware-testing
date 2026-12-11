# Quick Start Guide - Expense Tracker Testing Framework

This guide will help you get started with the testing framework in just a few minutes!

## ⚡ 5-Minute Quick Start

### Step 1: Start the Application (2 minutes)

**Terminal 1 - Backend:**
```bash
cd /Users/kirthishshetty/Desktop/Software\ Testing/Wallet-sotware-testing
npm install
npm start
# Wait for "Server running on port 5000"
```

**Terminal 2 - Frontend:**
```bash
cd /Users/kirthishshetty/Desktop/Software\ Testing/Wallet-sotware-testing/client
npm install
npm start
# Wait for "Compiled successfully!"
# Browser should open at http://localhost:3000
```

### Step 2: Run Selenium Tests (2 minutes)

**Terminal 3:**
```bash
cd /Users/kirthishshetty/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/selenium-pom

# Install dependencies (first time only)
mvn clean install -DskipTests

# Run tests
mvn clean test
```

**View Reports:**
- Open: `selenium-pom/reports/ExtentReport_[timestamp].html` in browser
- Screenshots: `selenium-pom/screenshots/`

### Step 3: Run Cypress Test (1 minute)

**Terminal 4:**
```bash
cd /Users/kirthishshetty/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/cypress

# Install dependencies (first time only)
npm install

# Run test
npm run test
```

**View Reports:**
- Open: `cypress/cypress/reports/mochawesome.html` in browser
- Videos: `cypress/cypress/videos/`

---

## 📊 What You'll See

### Selenium Test Execution
```
[INFO] ============================================
[INFO] Test Suite Execution Started
[INFO] ============================================
[INFO] Starting test: testUserRegistration
[INFO] ✓ Test Passed: User Registration
[INFO] Starting test: testLoginWithValidCredentials
[INFO] ✓ Test Passed: User Login
...
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
```

### Cypress Test Execution
```
  Expense Tracker - End-to-End User Journey
    ✓ Complete User Journey: Login → Add → View → Update → Delete (15234ms)
    ✓ Verify all required form fields (3451ms)

  2 passing (19s)
```

---

## 🎯 Key Test Scenarios

### Selenium (6 Tests)
1. ✅ User Registration
2. ✅ User Login
3. ✅ Add Expense
4. ✅ View Dashboard Statistics
5. ✅ Update Expense
6. ✅ Delete Expense

### Cypress (1 Complete Journey)
- Full workflow from Login to Logout with all CRUD operations

---

## 📁 Where to Find Everything

```
testing-framework/
├── selenium-pom/
│   ├── reports/              ← Extent HTML Reports
│   ├── screenshots/          ← Test Screenshots
│   └── logs/                 ← Execution Logs
│
├── cypress/
│   └── cypress/
│       ├── reports/          ← Mochawesome HTML Reports
│       ├── screenshots/      ← Test Screenshots
│       └── videos/           ← Test Videos
│
├── jmeter/
│   └── results/              ← Load Test Results
│
├── defects/                  ← Defect Reports
└── reports/                  ← Traceability Matrix
```

---

## 🐛 Common Issues & Solutions

### Issue 1: Application Not Running
**Error:** Connection refused / Cannot connect to localhost
**Solution:**
```bash
# Check if apps are running
lsof -i :3000  # Frontend
lsof -i :5000  # Backend

# If not running, start them in separate terminals
```

### Issue 2: Maven Dependencies
**Error:** Could not resolve dependencies
**Solution:**
```bash
cd selenium-pom
mvn clean install -U  # Force update
```

### Issue 3: Cypress Installation
**Error:** Cypress binary not found
**Solution:**
```bash
cd cypress
rm -rf node_modules package-lock.json
npm install
npx cypress verify
```

### Issue 4: Browser Driver Issues
**Error:** WebDriver not found
**Solution:**
- WebDriverManager handles this automatically
- If issues persist, delete `~/.cache/selenium` and re-run

---

## 🎨 Customization

### Change Browser (Selenium)
```bash
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Run Specific Test (Selenium)
```bash
mvn test -Dtest=ExpenseTrackerTests#testLoginWithValidCredentials
```

### Run Cypress Interactively
```bash
cd cypress
npm run cypress:open
# Click on the test file to run
```

---

## 📈 Understanding Reports

### Extent Report (Selenium)
- **Summary:** Pass/Fail counts, execution time
- **Test Details:** Each test with steps, logs, screenshots
- **Charts:** Pie chart showing test distribution
- **System Info:** Environment details

### Mochawesome Report (Cypress)
- **Overview:** Test suite summary
- **Test Details:** Expandable test cases
- **Charts:** Pass/Fail visualization
- **Screenshots:** Embedded in report

---

## 🚀 Next Steps

1. **Explore the Code:**
   - Page Objects: `selenium-pom/src/main/java/com/expensetracker/pages/`
   - Test Cases: `selenium-pom/src/test/java/com/expensetracker/tests/`
   - Cypress Tests: `cypress/cypress/e2e/`

2. **Run Load Tests:**
   ```bash
   cd jmeter
   jmeter -n -t ExpenseTracker_LoadTest.jmx -l results/results.jtl -e -o results/html-report
   ```

3. **Review Documentation:**
   - Main README: `testing-framework/README.md`
   - Traceability Matrix: `reports/Traceability_Matrix.md`
   - Defect Report: `defects/Defect_Report_Template.md`

4. **Setup Jenkins:**
   - Follow instructions in main README
   - Use `jenkins/Jenkinsfile`

---

## 💡 Pro Tips

1. **Keep Applications Running:**
   - Leave backend and frontend running while testing
   - Saves time between test runs

2. **Watch Mode:**
   - Cypress has built-in watch mode for development
   - Selenium tests can be run individually for debugging

3. **Clean Reports:**
   ```bash
   # Clean old reports
   cd selenium-pom
   rm -rf reports/* screenshots/* logs/*
   
   cd ../cypress
   rm -rf cypress/screenshots/* cypress/videos/*
   ```

4. **Quick Re-run:**
   ```bash
   # Selenium (skip install if already done)
   cd selenium-pom && mvn test
   
   # Cypress
   cd cypress && npm run test
   ```

---

## ✅ Verification Checklist

After setup, verify:
- [ ] Application running on localhost:3000
- [ ] API responding on localhost:5000
- [ ] Selenium tests completed (6 tests)
- [ ] Cypress test completed (1 E2E journey)
- [ ] Reports generated successfully
- [ ] Screenshots captured
- [ ] Logs created

---

## 📞 Need Help?

If you encounter issues:
1. Check application logs (server.log, client.log)
2. Review test logs (selenium-pom/logs/automation.log)
3. Verify prerequisites are installed
4. Refer to main README for detailed troubleshooting

---

**You're all set! Happy Testing! 🎉**
