# Jenkins Pipeline Setup Guide

## ✅ Jenkins Job Created Successfully!

The Jenkins pipeline has been set up with **9 stages** for comprehensive testing.

---

## 📋 Prerequisites

Before running the Jenkins pipeline, make sure:

### 1. **Backend is Running** (Port 5001)
```bash
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing
npm start
```

### 2. **Frontend is Running** (Port 3000)
Open a **new terminal**:
```bash
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing/client
npm start
```

### 3. **Verify Applications are Running**
```bash
# Check backend
curl http://localhost:5001/api/health || echo "Backend NOT running"

# Check frontend
curl http://localhost:3000 || echo "Frontend NOT running"
```

---

## 🚀 Running the Jenkins Pipeline

### Step 1: Open Jenkins
```bash
open http://localhost:8080/job/Expense-Tracker-Testing
```

**Or manually navigate to:**
- http://localhost:8080
- Click on "Expense-Tracker-Testing"

### Step 2: Start a Build
1. Click **"Build with Parameters"** (left sidebar)
2. Configure:
   - **TEST_SUITE**: `all` (runs all tests)
   - **BROWSER**: `chrome` (or firefox/edge)
   - **BASE_URL**: `http://localhost:3000` (default)
3. Click **"Build"**

### Step 3: Watch the Pipeline Execute
You'll see **9 stages** running:
1. ✅ **Checkout** - Verify local project
2. ✅ **Environment Setup** - Check Java, Maven, Node, NPM
3. ✅ **Start Application** - Verify ports
4. ✅ **Run Selenium Tests** - 6 POM test cases
5. ✅ **Run Cypress Tests** - 2 E2E test cases
6. ✅ **Run JMeter Tests** - 400 load test requests
7. ✅ **Generate Consolidated Report** - Summary
8. ✅ **Archive Artifacts** - Save reports
9. ✅ **Cleanup** - Finish pipeline

---

## 📊 Viewing Test Results

### Selenium Reports
- **Location**: `testing-framework/selenium-pom/extent-reports/`
- **View**: Open `ExtentReport.html` in browser

### Cypress Reports  
- **Location**: `testing-framework/cypress/cypress/reports/`
- **View**: Open `mochawesome.html` in browser

### JMeter Reports
- **Location**: `testing-framework/jmeter/results/html-report/`
- **View**: Open `index.html` in browser

### Jenkins Console Output
- Click on build number (e.g., #1, #2)
- Click "Console Output" to see detailed logs

---

## 🔧 Troubleshooting

### Issue: "Port already in use"
```bash
# Kill processes on ports
lsof -ti:5001 | xargs kill -9
lsof -ti:3000 | xargs kill -9
```

### Issue: "Build fails at Stage 1"
Check that the project path is correct:
```bash
ls -la "/Users/kirthishshetty/Desktop/Software Testing/Wallet-sotware-testing"
```

### Issue: "Build fails at Stage 4 (Selenium)"
Make sure:
1. Frontend is running on port 3000
2. Backend is running on port 5001
3. Chrome browser is installed

### Issue: "Jenkins not responding"
```bash
brew services restart jenkins
sleep 10
open http://localhost:8080
```

---

## 🔄 Resetting Jenkins Job

If you need to recreate the Jenkins job:

```bash
cd ~/Desktop/Software\ Testing/Wallet-sotware-testing/testing-framework/jenkins
./setup-jenkins.sh
```

---

## 📝 Test Case Summary

### Selenium Tests (6 cases)
- TC-001: User Registration
- TC-002: Login with Valid Credentials
- TC-003: Add New Expense
- TC-004: Dashboard Statistics Validation
- TC-005: Update Expense
- TC-006: Delete Expense

### Cypress Tests (2 cases)
- TC-007: Complete User Journey
- TC-008: Form Validation Testing

### JMeter Tests (3 scenarios)
- TC-009: Normal Load (50 users)
- TC-010: Stress Test (100 users)
- TC-011: Spike Test (250 users)

---

## ✅ Success Criteria

A successful build will show:
- ✅ All 9 stages completed
- ✅ 6/6 Selenium tests passed
- ✅ 2/2 Cypress tests passed
- ✅ 400 JMeter requests (99%+ success rate)
- ✅ Green checkmark on build number

---

## 📞 Need Help?

Review the full demonstration guide:
```bash
open ~/Desktop/Software\ Testing/Wallet-sotware-testing/DEMONSTRATION_GUIDE.md
```
