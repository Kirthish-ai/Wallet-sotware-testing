# 🚀 Quick Start Guide - Expense Tracker Testing

## 📦 What You Have

A complete testing framework with:
- ✅ **Selenium POM** - 6 test cases (100% automated)
- ✅ **Cypress E2E** - 2 test scenarios (100% automated)  
- ✅ **JMeter Load Tests** - 3 performance scenarios (400 requests)
- ✅ **Jenkins CI/CD Pipeline** - 9-stage automated pipeline
- ✅ **Extent Reports** - Beautiful HTML test reports
- ✅ **Defect Reports** - Sample defect documentation
- ✅ **Traceability Matrix** - Requirements coverage tracking

---

## ⚡ Quick Run (3 Steps)

### Step 1: Start the Application
```bash
# Terminal 1 - Start backend
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing
npm start

# Terminal 2 - Start frontend (NEW TERMINAL)
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing/client
npm start
```

### Step 2: Run Tests

#### Option A: Run All Tests with Jenkins (Recommended)
```bash
# Wait 10-15 seconds for Jenkins to start, then:
open http://localhost:8080/job/Expense-Tracker-Testing
# Click "Build with Parameters" → Select "all" → Click "Build"
```

#### Option B: Run Individual Test Suites

**Selenium Tests:**
```bash
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/selenium-pom
mvn clean test
```

**Cypress Tests:**
```bash
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/cypress
npx cypress run
```

**JMeter Tests:**
```bash
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/jmeter
./run-jmeter.sh
```

### Step 3: View Reports

**Selenium:**
```bash
open ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/selenium-pom/extent-reports/ExtentReport.html
```

**Cypress:**
```bash
open ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/cypress/cypress/reports/mochawesome.html
```

**JMeter:**
```bash
open ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/jmeter/results/html-report/index.html
```

---

## 📚 Detailed Guides

| Guide | Purpose |
|-------|---------|
| `JENKINS_SETUP_GUIDE.md` | Complete Jenkins pipeline documentation |
| `DEMONSTRATION_GUIDE.md` | Full 20-minute demo walkthrough |
| `TEST_CASES_SUMMARY.md` | All 11 test cases with details |
| `QUICK_DEMO_COMMANDS.md` | Copy-paste command cheat sheet |

---

## 🔧 Troubleshooting

**Port already in use:**
```bash
lsof -ti:5001 | xargs kill -9  # Kill backend
lsof -ti:3000 | xargs kill -9  # Kill frontend
```

**Jenkins not working:**
```bash
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/jenkins
./setup-jenkins.sh
```

**Tests failing:**
1. Make sure backend is on port 5001
2. Make sure frontend is on port 3000
3. Check Chrome browser is installed

---

## 📊 Expected Results

When everything runs successfully:

| Test Suite | Tests | Pass Rate | Duration |
|------------|-------|-----------|----------|
| Selenium   | 6     | 100%      | ~50s     |
| Cypress    | 2     | 100%      | ~35s     |
| JMeter     | 400   | 99.5%     | ~30s     |

**Total**: 11 test cases, 408 total assertions

---

## 🎯 For Demonstration

1. **Start Apps** (2 minutes)
2. **Run Jenkins Pipeline** (2 minutes)
3. **Show Reports** (3 minutes)
4. **Explain Test Cases** (3 minutes)

**Total Demo Time**: ~10 minutes

---

## ✅ Verification Checklist

Before demo/presentation:
- [ ] Backend running on 5001
- [ ] Frontend running on 3000
- [ ] Jenkins accessible at http://localhost:8080
- [ ] Can login to app: kirthishshetty@gmail.com / Kir@9560
- [ ] Chrome browser installed

---

## 🚨 Important Commands

```bash
# Full system check
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing
./START_APP.sh  # Checks everything and starts backend

# Open Jenkins
open http://localhost:8080/job/Expense-Tracker-Testing

# Check ports
lsof -ti:5001  # Backend
lsof -ti:3000  # Frontend
```

---

**You're all set! 🎉**
