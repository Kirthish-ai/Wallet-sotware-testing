# Troubleshooting Guide - Expense Tracker Testing Framework

This guide helps you resolve common issues when running the test automation framework.

---

## 🔧 Common Issues & Solutions

### 1. Application Not Starting

#### Issue: Backend not running on port 5000
**Error Message:**
```
Connection refused: localhost:5000
```

**Solutions:**
```bash
# Check if port is already in use
lsof -i :5000

# Kill the process if needed
kill -9 $(lsof -t -i:5000)

# Start backend
cd Wallet-sotware-testing
npm install
npm start
```

#### Issue: Frontend not running on port 3000
**Error Message:**
```
Cannot connect to localhost:3000
```

**Solutions:**
```bash
# Check if port is already in use
lsof -i :3000

# Kill the process if needed
kill -9 $(lsof -t -i:3000)

# Start frontend
cd Wallet-sotware-testing/client
npm install
npm start
```

---

### 2. Selenium Issues

#### Issue: WebDriver not found
**Error Message:**
```
WebDriver executable not found
```

**Solution:**
- WebDriverManager handles this automatically
- If issues persist:
```bash
# Clear WebDriver cache
rm -rf ~/.cache/selenium

# Re-run tests
cd selenium-pom
mvn clean test
```

#### Issue: Browser not opening
**Error Message:**
```
SessionNotCreatedException: Could not start a new session
```

**Solutions:**
1. **Update Chrome browser:**
```bash
# Check Chrome version
google-chrome --version  # Linux
/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome --version  # Mac
```

2. **Clear browser cache:**
```bash
rm -rf ~/Library/Application\ Support/Google/Chrome/  # Mac
```

3. **Run in headless mode:** Edit `DriverManager.java`:
```java
chromeOptions.addArguments("--headless");
```

#### Issue: Tests timing out
**Error Message:**
```
TimeoutException: Expected condition failed
```

**Solutions:**
1. Increase wait time in `BasePage.java`:
```java
this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increase from 10
```

2. Check application is fully loaded before running tests

#### Issue: Maven build fails
**Error Message:**
```
Could not resolve dependencies
```

**Solutions:**
```bash
# Clean Maven repository
rm -rf ~/.m2/repository

# Force update dependencies
mvn clean install -U

# Or download dependencies
mvn dependency:resolve
```

---

### 3. Cypress Issues

#### Issue: Cypress not installed
**Error Message:**
```
Cypress binary not found
```

**Solutions:**
```bash
cd cypress

# Remove node_modules and reinstall
rm -rf node_modules package-lock.json
npm install

# Verify Cypress
npx cypress verify

# If still failing, install manually
npx cypress install
```

#### Issue: Cypress opens but tests don't run
**Error Message:**
```
Error: Cannot find module
```

**Solutions:**
```bash
# Clear Cypress cache
npx cypress cache clear

# Reinstall
npm install cypress --save-dev
```

#### Issue: Tests fail with timeout
**Error Message:**
```
Timed out retrying after 10000ms
```

**Solutions:**
1. Increase timeout in `cypress.config.js`:
```javascript
defaultCommandTimeout: 20000,  // Increase from 10000
pageLoadTimeout: 60000
```

2. Check application is running before tests

#### Issue: Screenshots not captured
**Solution:**
```bash
# Ensure screenshots folder exists
mkdir -p cypress/screenshots

# Check permissions
chmod -R 755 cypress/screenshots
```

---

### 4. JMeter Issues

#### Issue: JMeter not found
**Error Message:**
```
jmeter: command not found
```

**Solutions:**
1. **Install JMeter:**
```bash
# Mac with Homebrew
brew install jmeter

# Or download manually
# Visit: https://jmeter.apache.org/download_jmeter.cgi
```

2. **Add to PATH:**
```bash
# Add to ~/.zshrc or ~/.bash_profile
export PATH="/path/to/apache-jmeter/bin:$PATH"

# Reload shell
source ~/.zshrc
```

3. **Verify installation:**
```bash
jmeter -v
```

#### Issue: JMeter GUI won't start
**Solution:**
```bash
# Check Java version (needs 8+)
java -version

# Increase heap size
export JVM_ARGS="-Xms1g -Xmx4g"
jmeter
```

#### Issue: Tests fail with connection errors
**Error Message:**
```
Connection refused
```

**Solutions:**
1. Verify backend is running: `curl http://localhost:5000/api`
2. Check JMeter configuration:
   - BASE_URL: localhost
   - PORT: 5000
3. Reduce concurrent users to test gradually

#### Issue: Out of memory error
**Solution:**
```bash
# Increase JVM heap size
export JVM_ARGS="-Xms2g -Xmx4g"

# Run tests
jmeter -n -t test.jmx -l results.jtl
```

---

### 5. Report Generation Issues

#### Issue: Extent Report not generated
**Solutions:**
```bash
# Check reports directory exists
mkdir -p selenium-pom/reports

# Check permissions
chmod -R 755 selenium-pom/reports

# Verify ExtentManager is initialized in tests
```

#### Issue: Screenshots not in report
**Solutions:**
1. Verify screenshots directory:
```bash
ls -la selenium-pom/screenshots/
```

2. Check ScreenshotUtil is called in tests
3. Verify file paths in ExtentManager

#### Issue: Mochawesome report not generated
**Solutions:**
```bash
cd cypress

# Reinstall mochawesome
npm install --save-dev mochawesome mochawesome-merge mochawesome-report-generator

# Check cypress.config.js has correct reporter settings
```

---

### 6. Jenkins Issues

#### Issue: Jenkins pipeline fails at checkout
**Solution:**
```groovy
// Ensure correct Git configuration in Jenkinsfile
checkout scm
```

#### Issue: Tests don't run in Jenkins
**Solutions:**
1. **Verify tools are configured in Jenkins:**
   - Manage Jenkins → Global Tool Configuration
   - Add Maven, JDK, NodeJS

2. **Check tool names match Jenkinsfile:**
```groovy
tools {
    maven 'Maven-3.9.0'  // Must match Jenkins config
    jdk 'JDK-11'         // Must match Jenkins config
}
```

#### Issue: Application won't start in Jenkins
**Solutions:**
1. **Use different ports for Jenkins:**
```groovy
environment {
    FRONTEND_PORT = '3001'
    BACKEND_PORT = '5001'
}
```

2. **Add health checks:**
```groovy
sh 'curl --retry 10 --retry-delay 3 http://localhost:3000'
```

---

### 7. macOS Specific Issues

#### Issue: Permission denied
**Solution:**
```bash
# Make scripts executable
chmod +x testing-framework/RUN_ALL_TESTS.sh

# Fix directory permissions
chmod -R 755 testing-framework/
```

#### Issue: Chrome security warning
**Solution:**
```bash
# Disable security features for testing (use with caution)
# Add to ChromeOptions in DriverManager.java:
chromeOptions.addArguments("--no-sandbox");
chromeOptions.addArguments("--disable-dev-shm-usage");
```

#### Issue: Port already in use
**Solution:**
```bash
# Find and kill process
lsof -ti:3000 | xargs kill -9
lsof -ti:5000 | xargs kill -9
```

---

## 🔍 Debugging Tips

### 1. Enable Verbose Logging

**Selenium:**
```java
// In BaseTest.java
System.setProperty("webdriver.chrome.verboseLogging", "true");
```

**Cypress:**
```javascript
// Run with debug mode
DEBUG=cypress:* npm run test
```

### 2. Run Tests One at a Time

**Selenium:**
```bash
# Run specific test
mvn test -Dtest=ExpenseTrackerTests#testLoginWithValidCredentials
```

**Cypress:**
```bash
# Open test runner for interactive debugging
npm run cypress:open
```

### 3. Check Logs

**Application Logs:**
```bash
tail -f server.log
tail -f client.log
```

**Test Logs:**
```bash
tail -f selenium-pom/logs/automation.log
```

### 4. Browser DevTools

Add breakpoint in test:
```java
// Add this to pause execution
Thread.sleep(10000); // 10 seconds to inspect
```

### 5. Screenshot Everything

Modify BaseTest.java to capture more screenshots:
```java
@BeforeMethod
public void takeScreenshot() {
    ScreenshotUtil.captureScreenshot(driver, "before_" + testName);
}
```

---

## 📊 Performance Issues

### Tests Running Slow

**Solutions:**
1. **Reduce implicit waits:**
```java
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
```

2. **Use explicit waits only when needed**

3. **Run tests in parallel:** Update testng.xml:
```xml
<suite name="Suite" parallel="tests" thread-count="3">
```

4. **Use headless mode:**
```java
chromeOptions.addArguments("--headless");
```

---

## 🆘 Emergency Procedures

### Complete Reset

If nothing works, start fresh:

```bash
# 1. Stop all processes
pkill -f node
pkill -f chrome
pkill -f java

# 2. Clean all caches
rm -rf ~/.m2/repository
rm -rf node_modules
rm -rf ~/.cache/selenium

# 3. Reinstall dependencies
cd Wallet-sotware-testing
npm install
cd client && npm install && cd ..

cd testing-framework/selenium-pom
mvn clean install -U

cd ../cypress
npm install

# 4. Restart
npm start  # Backend
cd client && npm start  # Frontend
cd testing-framework/selenium-pom && mvn test
```

---

## 📞 Getting Help

### Check Documentation
1. Main README: `testing-framework/README.md`
2. Quick Start: `testing-framework/QUICK_START.md`
3. Summary: `TESTING_FRAMEWORK_SUMMARY.md`

### Useful Commands

**Check versions:**
```bash
java -version
mvn -version
node --version
npm --version
google-chrome --version
```

**Check processes:**
```bash
ps aux | grep node
ps aux | grep java
```

**Check ports:**
```bash
lsof -i :3000
lsof -i :5000
netstat -an | grep LISTEN
```

### Log Files Location
- Application Backend: `server.log`
- Application Frontend: `client.log`
- Selenium Tests: `selenium-pom/logs/automation.log`
- Cypress Tests: Check terminal output
- JMeter Tests: `jmeter/jmeter.log`

---

## ✅ Verification Checklist

Before reporting an issue, verify:

- [ ] Java 11+ installed
- [ ] Maven 3.6+ installed
- [ ] Node.js 16+ installed
- [ ] Chrome browser latest version
- [ ] Application running (localhost:3000, localhost:5000)
- [ ] Dependencies installed (`npm install`, `mvn install`)
- [ ] Ports not blocked by firewall
- [ ] No other processes using ports 3000/5000
- [ ] Sufficient disk space
- [ ] Read/write permissions on directories

---

## 🔗 External Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [Cypress Documentation](https://docs.cypress.io/)
- [JMeter Documentation](https://jmeter.apache.org/usermanual/)
- [TestNG Documentation](https://testng.org/doc/documentation-main.html)
- [Maven Documentation](https://maven.apache.org/guides/)

---

**Still stuck? Check application logs, test logs, and browser console for more details!**
