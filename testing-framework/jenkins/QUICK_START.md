# 🚀 Jenkins Quick Start - Run Your First Build

## ✅ Current Status

Your Jenkins pipeline is **LIVE and READY**!

- ✅ Jenkins running at: http://localhost:8080
- ✅ Job created: "Expense-Tracker-Testing"  
- ✅ Browser opened with your job

---

## 🎮 Run Your First Build NOW (3 Steps)

### Step 1: Locate Your Job

You should see this in Jenkins:

```
┌─────────────────────────────────────────┐
│ Jenkins Dashboard                       │
├─────────────────────────────────────────┤
│                                         │
│ 📁 Expense-Tracker-Testing  ← YOUR JOB │
│                                         │
│    Status: Not built yet                │
│                                         │
└─────────────────────────────────────────┘
```

### Step 2: Click "Build with Parameters"

Look for this button on the left sidebar:

```
┌─────────────────────┐
│ ⚙️ Build with      │
│    Parameters       │  ← CLICK THIS
└─────────────────────┘
```

### Step 3: Set Parameters & Build

You'll see a form like this:

```
┌───────────────────────────────────────┐
│ Build with Parameters                 │
├───────────────────────────────────────┤
│                                       │
│ TEST_SUITE: [all ▼]                  │
│    └─ all ✓                          │
│       selenium                        │
│       cypress                         │
│       jmeter                          │
│                                       │
│ BROWSER: [chrome ▼]                  │
│    └─ chrome ✓                       │
│       firefox                         │
│       edge                            │
│                                       │
│ BASE_URL: http://localhost:3000      │
│                                       │
│         [ Build ]  ← CLICK           │
└───────────────────────────────────────┘
```

**Select:**
- TEST_SUITE: `all` (runs everything)
- BROWSER: `chrome`
- BASE_URL: `http://localhost:3000` (default)

**Click: `Build`**

---

## 🎬 What Happens Next?

### Build Starts Immediately

You'll see:

```
Build History
┌──────────────────────────────┐
│ #1  Dec 10, 2026 7:16 PM    │  ← Your build
│     ⚙️ IN PROGRESS           │
│     Console Output           │
└──────────────────────────────┘
```

### Live Progress (Click build #1)

```
Stage View
┌────────────────────────────────────┐
│ Checkout            ✅ 10s         │
│ Environment Setup   ✅ 15s         │
│ Start Application   ⚙️ Running...  │
│ Selenium Tests      ⏳ Pending     │
│ Cypress Tests       ⏳ Pending     │
│ JMeter Tests        ⏳ Pending     │
│ Generate Report     ⏳ Pending     │
│ Archive Artifacts   ⏳ Pending     │
└────────────────────────────────────┘
```

### Console Output (Real-time logs)

Click **"Console Output"** to watch:

```
Started by user admin
Running as SYSTEM
Building in workspace...
[Pipeline] stage (Checkout)
[Pipeline] git
Cloning repository...
[Pipeline] stage (Environment Setup)
Java version: 21.0.5
Maven version: 3.9.0
Node version: 18.20.0
[Pipeline] stage (Start Application)
Starting backend on port 5001...
Starting frontend on port 3000...
✓ Applications started successfully
[Pipeline] stage (Selenium Tests)
Running Selenium POM tests...
✓ testUserRegistration - PASSED
✓ testLoginWithValidCredentials - PASSED
✓ testAddExpense - PASSED
✓ testDashboardStatistics - PASSED
✓ testUpdateExpense - PASSED
✓ testDeleteExpense - PASSED
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
...
```

---

## ✅ Build Complete!

After 5-8 minutes, you'll see:

```
Build History
┌──────────────────────────────┐
│ #1  Dec 10, 2026 7:24 PM    │
│     ✅ SUCCESS (8m 15s)      │  ← GREEN = SUCCESS
│     Console Output           │
│     Test Result              │
│     Selenium Test Report     │
│     Cypress Test Report      │
│     JMeter Load Test Report  │
└──────────────────────────────┘
```

---

## 📊 View Your Reports

### 1. Test Result Summary

Click **"Test Result"** to see:

```
Test Result
┌──────────────────────────────────┐
│ ✅ All tests passed              │
│                                  │
│ Total: 8 tests                   │
│ ✅ Passed: 8                     │
│ ❌ Failed: 0                     │
│ ⏭️  Skipped: 0                   │
│                                  │
│ Duration: 2m 30s                 │
└──────────────────────────────────┘
```

### 2. Selenium Test Report

Click **"Selenium Test Report"** → Beautiful Extent Report opens

Shows:
- Dashboard with charts
- Individual test details
- Screenshots
- Execution timeline

### 3. Cypress Test Report

Click **"Cypress Test Report"** → Mochawesome HTML opens

Shows:
- Test suite summary
- Screenshots of test steps
- Video recordings
- Execution time

### 4. JMeter Load Test Report

Click **"JMeter Load Test Report"** → Performance dashboard

Shows:
- Response time graphs
- Throughput charts
- Error rate (0.5%)
- Performance over time

---

## 🎯 If You Don't See "Build with Parameters"

If you only see "Build Now":

1. Click **"Build Now"** (uses default parameters)
2. After first build, "Build with Parameters" will appear
3. Future builds can use custom parameters

---

## 📱 Quick Actions

### View Latest Build
```
Click: Expense-Tracker-Testing → #1
```

### Stop Running Build
```
Click: Red X button during build
```

### Rebuild
```
Click: "Build Again" in build page
```

### Delete Build
```
Build page → Delete Build
```

---

## 🔄 Run Another Build

After first build:

1. Go back to job: "Expense-Tracker-Testing"
2. Click "Build with Parameters"
3. Try different combinations:
   - **Only Selenium:** TEST_SUITE = `selenium`
   - **Only Cypress:** TEST_SUITE = `cypress`
   - **Only JMeter:** TEST_SUITE = `jmeter`
   - **Firefox Browser:** BROWSER = `firefox`

---

## 📈 Build Trends

After multiple builds, Jenkins shows:

```
Build Trend
     ✅ ✅ ✅ ✅ ✅
#5   #4 #3 #2 #1

Test Result Trend
  8  ┐
  6  │  ✅✅✅✅✅
  4  │
  2  │
  0  └─────────────
     #1 #2 #3 #4 #5
```

---

## ⚡ Expected Build Time

```
Stage Breakdown:
- Checkout:         ~10 seconds
- Environment:      ~15 seconds  
- Start Apps:       ~30 seconds
- Selenium Tests:   ~45 seconds
- Cypress Tests:    ~35 seconds
- JMeter Tests:     ~90 seconds
- Reports:          ~10 seconds
- Archive:          ~10 seconds
- Cleanup:          ~5 seconds
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Total:              ~5-8 minutes
```

---

## 🎨 Blue Ocean View (Optional)

For a modern UI, install Blue Ocean plugin:

1. Manage Jenkins → Manage Plugins
2. Search "Blue Ocean"
3. Install
4. Click "Open Blue Ocean"
5. See pipeline visualization!

---

## 🐛 Common Issues

### Issue: "No such job"
**Solution:** Refresh Jenkins page (F5)

### Issue: Build fails at "Start Application"
**Solution:** 
```bash
# Check ports are free
lsof -i :3000
lsof -i :5001
# Kill if needed
```

### Issue: "Tool not configured"
**Solution:** 
- Manage Jenkins → Global Tool Configuration
- Configure JDK-11, Maven-3.9.0, NodeJS-18

### Issue: Can't see reports
**Solution:** Install HTML Publisher Plugin
- Manage Jenkins → Manage Plugins
- Search "HTML Publisher"
- Install & restart Jenkins

---

## 🎉 You're All Set!

Jenkins is configured and ready. Now:

1. ✅ Run your first build
2. ✅ View the reports
3. ✅ Check the console output
4. ✅ Explore Jenkins features

**Everything is automated from here!**

---

## 📞 Need Help?

**Job URL:** http://localhost:8080/job/Expense-Tracker-Testing

**Can't access Jenkins?**
```bash
# Check if running
brew services list | grep jenkins

# Restart if needed
brew services restart jenkins

# Access at
open http://localhost:8080
```

---

## 🚀 Next Level

After your first successful build:

1. **Set up GitHub webhook** - Auto-build on push
2. **Schedule builds** - Run tests nightly
3. **Email notifications** - Get alerts
4. **Parallel execution** - Faster builds
5. **Code coverage** - Add JaCoCo reports

---

**🎯 ACTION REQUIRED:** Click "Build with Parameters" in Jenkins NOW!

Build #1 awaits... 🚀
