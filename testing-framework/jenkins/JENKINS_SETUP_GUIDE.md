# Jenkins Pipeline Setup Guide

## 📋 Overview

This guide will help you set up Jenkins locally and configure the CI/CD pipeline for the Expense Tracker testing framework.

---

## 🎯 Prerequisites

Before setting up Jenkins, ensure you have:
- ✅ Java 11 or higher installed
- ✅ Maven installed
- ✅ Node.js 18+ installed
- ✅ JMeter installed (via Homebrew)
- ✅ Git installed
- ✅ Chrome browser installed

---

## 📥 Step 1: Install Jenkins

### Option A: Using Homebrew (macOS - Recommended)

```bash
# Install Jenkins
brew install jenkins-lts

# Start Jenkins service
brew services start jenkins-lts

# Jenkins will be available at: http://localhost:8080
```

### Option B: Using Docker

```bash
# Pull Jenkins image
docker pull jenkins/jenkins:lts

# Run Jenkins container
docker run -d \
  --name jenkins \
  -p 8080:8080 \
  -p 50000:50000 \
  -v jenkins_home:/var/jenkins_home \
  jenkins/jenkins:lts

# Get initial admin password
docker exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword
```

### Option C: Download WAR file

```bash
# Download Jenkins
wget http://mirrors.jenkins.io/war-stable/latest/jenkins.war

# Run Jenkins
java -jar jenkins.war --httpPort=8080
```

---

## 🔐 Step 2: Initial Jenkins Setup

1. **Access Jenkins:**
   - Open browser: `http://localhost:8080`

2. **Unlock Jenkins:**
   ```bash
   # Get initial admin password
   cat ~/.jenkins/secrets/initialAdminPassword
   # Or if using Homebrew:
   cat /usr/local/var/jenkins_home/secrets/initialAdminPassword
   ```
   - Copy the password and paste it in the browser

3. **Install Plugins:**
   - Select **"Install suggested plugins"**
   - Wait for installation to complete

4. **Create First Admin User:**
   - Username: `admin` (or your choice)
   - Password: `<your-password>`
   - Full name: `Your Name`
   - Email: `your-email@example.com`

5. **Jenkins URL:**
   - Keep default: `http://localhost:8080/`
   - Click **"Save and Finish"**

6. **Start Using Jenkins:**
   - Click **"Start using Jenkins"**

---

## 🔧 Step 3: Install Required Jenkins Plugins

Go to **Manage Jenkins** → **Manage Plugins** → **Available** tab

Install these plugins:
1. ✅ **Git Plugin** - For Git integration
2. ✅ **Pipeline Plugin** - For pipeline jobs (usually pre-installed)
3. ✅ **HTML Publisher Plugin** - For publishing HTML reports
4. ✅ **Performance Plugin** - For JMeter reports
5. ✅ **Email Extension Plugin** - For email notifications
6. ✅ **NodeJS Plugin** - For Node.js support
7. ✅ **Maven Integration Plugin** - For Maven projects
8. ✅ **JUnit Plugin** - For test reports (usually pre-installed)
9. ✅ **Workspace Cleanup Plugin** - For cleaning workspace

**How to Install:**
```
1. Search for plugin name
2. Check the checkbox
3. Click "Install without restart"
4. Wait for installation
5. Restart Jenkins if required
```

---

## ⚙️ Step 4: Configure Global Tools

### Configure JDK

1. Go to **Manage Jenkins** → **Global Tool Configuration**
2. Scroll to **JDK** section
3. Click **"Add JDK"**
   - Name: `JDK-11`
   - Uncheck "Install automatically"
   - JAVA_HOME: `/usr/libexec/java_home -v 11` (run this command to get path)

### Configure Maven

1. Scroll to **Maven** section
2. Click **"Add Maven"**
   - Name: `Maven-3.9.0`
   - Install automatically: Check this
   - Version: Select latest 3.9.x

### Configure Node.js

1. Scroll to **NodeJS** section
2. Click **"Add NodeJS"**
   - Name: `NodeJS-18`
   - Install automatically: Check this
   - Version: Select Node.js 18.x or latest LTS

### Configure Git

1. Scroll to **Git** section
2. Git should be auto-detected
   - Path to Git executable: `git` (or `/usr/bin/git`)

**Save Configuration**

---

## 📦 Step 5: Create Jenkins Pipeline Job

### Option A: Pipeline from SCM (Recommended)

1. **Create New Job:**
   - Click **"New Item"** on Jenkins dashboard
   - Enter name: `Expense-Tracker-Testing`
   - Select **"Pipeline"**
   - Click **"OK"**

2. **Configure General Settings:**
   - Description: `Automated testing pipeline for Expense Tracker application`
   - Check **"Discard old builds"**
     - Strategy: Log Rotation
     - Max # of builds to keep: `10`

3. **Configure Pipeline:**
   - Definition: **"Pipeline script from SCM"**
   - SCM: **Git**
   - Repository URL: `https://github.com/Kirthish-ai/Wallet-sotware-testing.git`
   - Credentials: None (public repo)
   - Branch Specifier: `*/main` (or `*/master`)
   - Script Path: `testing-framework/jenkins/Jenkinsfile`

4. **Click "Save"**

### Option B: Pipeline Script Directly

1. **Create New Job:**
   - Click **"New Item"**
   - Enter name: `Expense-Tracker-Testing`
   - Select **"Pipeline"**
   - Click **"OK"**

2. **Configure Pipeline:**
   - Definition: **"Pipeline script"**
   - Copy entire content from `testing-framework/jenkins/Jenkinsfile`
   - Paste into Pipeline script box

3. **Click "Save"**

---

## 🚀 Step 6: Configure Build Parameters

The Jenkinsfile already has parameters defined. After first build, you'll see:

**Parameters:**
- `TEST_SUITE`: Choose which tests to run (all/selenium/cypress/jmeter)
- `BROWSER`: Browser for Selenium tests (chrome/firefox/edge)
- `BASE_URL`: Application URL (default: http://localhost:3000)

---

## 📧 Step 7: Configure Email Notifications (Optional)

1. **Go to:** Manage Jenkins → Configure System
2. **Scroll to:** Extended E-mail Notification
3. **Configure SMTP:**
   - SMTP server: `smtp.gmail.com`
   - SMTP Port: `587`
   - Credentials: Add Gmail credentials
   - Use SSL: Check
   - Default Recipients: `your-email@example.com`

4. **For Gmail:**
   - Enable 2-factor authentication
   - Generate App Password
   - Use App Password in Jenkins credentials

---

## ▶️ Step 8: Run Your First Build

### Option 1: Manual Build

1. Go to job: `Expense-Tracker-Testing`
2. Click **"Build with Parameters"**
3. Select:
   - TEST_SUITE: `all`
   - BROWSER: `chrome`
   - BASE_URL: `http://localhost:3000`
4. Click **"Build"**

### Option 2: Automatic Trigger

Configure webhook for automatic builds on Git push:

1. **GitHub Webhook Setup:**
   - Go to GitHub repository settings
   - Webhooks → Add webhook
   - Payload URL: `http://your-jenkins-url:8080/github-webhook/`
   - Content type: `application/json`
   - Select events: Push events
   - Active: Check

2. **Jenkins Configuration:**
   - Job → Configure → Build Triggers
   - Check **"GitHub hook trigger for GITScm polling"**
   - Save

---

## 📊 Step 9: View Build Results

### During Build:
- Watch **Console Output** in real-time
- Monitor build progress

### After Build:
1. **Test Results:**
   - Click on build number
   - View **Test Result** (JUnit results)

2. **HTML Reports:**
   - **Selenium Report:** Click "Selenium Test Report"
   - **Cypress Report:** Click "Cypress Test Report"
   - **JMeter Report:** Click "JMeter Load Test Report"

3. **Artifacts:**
   - Click **"Build Artifacts"**
   - Download reports, screenshots, logs

4. **Performance Trends:**
   - View **Performance Trend** (JMeter graphs)

---

## 🛠️ Step 10: Troubleshooting

### Issue 1: "Tool not found" Error

**Problem:** Maven/JDK/NodeJS not configured

**Solution:**
```bash
# Verify tools are installed
java -version
mvn -version
node -version

# Configure in Jenkins: Manage Jenkins → Global Tool Configuration
```

### Issue 2: Port Already in Use

**Problem:** Jenkins can't start on port 8080

**Solution:**
```bash
# Check what's using port 8080
lsof -i :8080

# Kill the process
kill -9 <PID>

# Or change Jenkins port
java -jar jenkins.war --httpPort=9090
```

### Issue 3: Application Not Starting

**Problem:** Backend/Frontend not starting in pipeline

**Solution:**
- Ensure ports 3000 and 5001 are free before build
- Check application dependencies are installed
- Review Console Output for errors

### Issue 4: Tests Failing in Jenkins but Pass Locally

**Problem:** Environment differences

**Solution:**
```bash
# Check Jenkins environment
echo $PATH
echo $JAVA_HOME
echo $M2_HOME

# Ensure Chrome/ChromeDriver versions match
google-chrome --version
chromedriver --version
```

### Issue 5: Permission Denied Errors

**Problem:** Jenkins user doesn't have permissions

**Solution:**
```bash
# Give Jenkins user permissions (macOS)
sudo chown -R jenkins:jenkins /var/jenkins_home

# Or run Jenkins as current user
```

---

## 📋 Build Pipeline Stages

Your Jenkins pipeline will execute these stages:

```
1. ✅ Checkout              - Clone Git repository
2. ✅ Environment Setup     - Verify tools installed
3. ✅ Start Application     - Start backend & frontend
4. ✅ Run Selenium Tests    - Execute POM tests
5. ✅ Run Cypress Tests     - Execute E2E tests
6. ✅ Run JMeter Tests      - Execute load tests
7. ✅ Generate Report       - Create consolidated report
8. ✅ Archive Artifacts     - Save reports & screenshots
9. ✅ Cleanup               - Stop apps, clean workspace
```

**Estimated Duration:** 5-8 minutes per full build

---

## 🎯 Best Practices

### 1. **Scheduled Builds**
Run tests automatically at specific times:

```groovy
// Add to Jenkinsfile
triggers {
    cron('H 2 * * 1-5')  // Run at 2 AM, Monday-Friday
}
```

### 2. **Parallel Execution**
Run different test suites in parallel:

```groovy
// Modify Jenkinsfile
parallel {
    stage('Selenium') { /* ... */ }
    stage('Cypress') { /* ... */ }
    stage('JMeter') { /* ... */ }
}
```

### 3. **Build Retention**
Keep only recent builds:
- Keep builds: Last 10 builds
- Keep artifacts: Last 5 builds

### 4. **Notifications**
Set up notifications for:
- ✅ Build success
- ❌ Build failures
- ⚠️ Unstable builds

### 5. **Code Quality Gates**
Add quality gates:
- Minimum test pass rate: 95%
- Maximum response time: 10s
- Zero critical defects

---

## 🌐 Remote Access (Optional)

### Access Jenkins from Outside

1. **Using ngrok:**
```bash
# Install ngrok
brew install ngrok

# Start tunnel
ngrok http 8080

# Use ngrok URL for GitHub webhooks
```

2. **Using SSH Tunnel:**
```bash
# Create tunnel
ssh -R 80:localhost:8080 serveo.net

# Access via: https://serveo.net
```

---

## 📚 Additional Resources

- **Jenkins Documentation:** https://www.jenkins.io/doc/
- **Pipeline Syntax:** https://www.jenkins.io/doc/book/pipeline/syntax/
- **Plugin Index:** https://plugins.jenkins.io/
- **Jenkins Best Practices:** https://www.jenkins.io/doc/book/pipeline/best-practices/

---

## ✅ Verification Checklist

Before running your first build, verify:

- [ ] Jenkins is running on http://localhost:8080
- [ ] All required plugins installed
- [ ] JDK-11 configured in Global Tool Configuration
- [ ] Maven-3.9.0 configured
- [ ] NodeJS-18 configured
- [ ] Git configured
- [ ] Pipeline job created: "Expense-Tracker-Testing"
- [ ] Jenkinsfile path correct: `testing-framework/jenkins/Jenkinsfile`
- [ ] Application dependencies installed (npm packages)
- [ ] Ports 3000, 5001 are free
- [ ] Chrome browser installed

---

## 🎉 Quick Start Commands

```bash
# 1. Install Jenkins
brew install jenkins-lts

# 2. Start Jenkins
brew services start jenkins-lts

# 3. Get initial password
cat /usr/local/var/jenkins_home/secrets/initialAdminPassword

# 4. Access Jenkins
open http://localhost:8080

# 5. After setup, trigger build from CLI (optional)
# Install Jenkins CLI
wget http://localhost:8080/jnlpJars/jenkins-cli.jar

# Trigger build
java -jar jenkins-cli.jar -s http://localhost:8080/ build Expense-Tracker-Testing

# 6. View Jenkins logs
tail -f /usr/local/var/log/jenkins/jenkins.log
```

---

## 📞 Support

If you encounter issues:

1. **Check Jenkins logs:**
   ```bash
   # macOS (Homebrew)
   tail -f /usr/local/var/log/jenkins/jenkins.log
   
   # Docker
   docker logs jenkins
   ```

2. **Check Build Console Output:**
   - Jenkins → Job → Build Number → Console Output

3. **Verify Environment:**
   ```bash
   # In Jenkins job, add this to debug
   sh 'env | sort'
   ```

---

**Setup Guide Version:** 1.0.0  
**Last Updated:** December 9, 2026  
**Tested On:** macOS with Homebrew installation
