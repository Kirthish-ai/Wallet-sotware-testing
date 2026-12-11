#!/bin/bash

##############################################################################
# Expense Tracker - Automated Test Execution Script
# This script runs all tests: Selenium, Cypress, and JMeter
##############################################################################

# Color codes for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Timestamp for reports
TIMESTAMP=$(date +%Y%m%d_%H%M%S)

echo -e "${BLUE}╔════════════════════════════════════════════════════════╗${NC}"
echo -e "${BLUE}║   Expense Tracker - Test Automation Framework         ║${NC}"
echo -e "${BLUE}║   Running All Tests: Selenium + Cypress + JMeter      ║${NC}"
echo -e "${BLUE}╚════════════════════════════════════════════════════════╝${NC}"
echo ""

# Get the base directory
BASE_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
APP_DIR="$(dirname "$BASE_DIR")"

echo -e "${YELLOW}Base Directory: $BASE_DIR${NC}"
echo -e "${YELLOW}Application Directory: $APP_DIR${NC}"
echo ""

##############################################################################
# Step 1: Check Prerequisites
##############################################################################
echo -e "${BLUE}[Step 1/7] Checking Prerequisites...${NC}"

# Check Java
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | head -n 1)
    echo -e "${GREEN}✓ Java installed: $JAVA_VERSION${NC}"
else
    echo -e "${RED}✗ Java not found. Please install Java 11+${NC}"
    exit 1
fi

# Check Maven
if command -v mvn &> /dev/null; then
    MVN_VERSION=$(mvn -version | head -n 1)
    echo -e "${GREEN}✓ Maven installed: $MVN_VERSION${NC}"
else
    echo -e "${RED}✗ Maven not found. Please install Maven${NC}"
    exit 1
fi

# Check Node.js
if command -v node &> /dev/null; then
    NODE_VERSION=$(node --version)
    echo -e "${GREEN}✓ Node.js installed: $NODE_VERSION${NC}"
else
    echo -e "${RED}✗ Node.js not found. Please install Node.js${NC}"
    exit 1
fi

# Check NPM
if command -v npm &> /dev/null; then
    NPM_VERSION=$(npm --version)
    echo -e "${GREEN}✓ NPM installed: $NPM_VERSION${NC}"
else
    echo -e "${RED}✗ NPM not found. Please install NPM${NC}"
    exit 1
fi

echo ""

##############################################################################
# Step 2: Start Application
##############################################################################
echo -e "${BLUE}[Step 2/7] Starting Expense Tracker Application...${NC}"

# Check if backend is already running
if lsof -Pi :5000 -sTCP:LISTEN -t >/dev/null ; then
    echo -e "${YELLOW}⚠ Backend already running on port 5000${NC}"
else
    echo -e "${YELLOW}Starting backend server...${NC}"
    cd "$APP_DIR"
    npm install > /dev/null 2>&1
    nohup npm start > server_$TIMESTAMP.log 2>&1 &
    BACKEND_PID=$!
    echo $BACKEND_PID > backend.pid
    echo -e "${GREEN}✓ Backend started (PID: $BACKEND_PID)${NC}"
fi

# Check if frontend is already running
if lsof -Pi :3000 -sTCP:LISTEN -t >/dev/null ; then
    echo -e "${YELLOW}⚠ Frontend already running on port 3000${NC}"
else
    echo -e "${YELLOW}Starting frontend application...${NC}"
    cd "$APP_DIR/client"
    npm install > /dev/null 2>&1
    nohup npm start > ../client_$TIMESTAMP.log 2>&1 &
    FRONTEND_PID=$!
    echo $FRONTEND_PID > ../frontend.pid
    echo -e "${GREEN}✓ Frontend started (PID: $FRONTEND_PID)${NC}"
fi

# Wait for applications to start
echo -e "${YELLOW}Waiting for applications to initialize (30 seconds)...${NC}"
sleep 30

# Verify applications are running
if curl -s http://localhost:5000/api > /dev/null; then
    echo -e "${GREEN}✓ Backend is responding${NC}"
else
    echo -e "${RED}✗ Backend is not responding${NC}"
fi

if curl -s http://localhost:3000 > /dev/null; then
    echo -e "${GREEN}✓ Frontend is responding${NC}"
else
    echo -e "${RED}✗ Frontend is not responding${NC}"
fi

echo ""

##############################################################################
# Step 3: Run Selenium Tests
##############################################################################
echo -e "${BLUE}[Step 3/7] Running Selenium POM Tests...${NC}"

cd "$BASE_DIR/selenium-pom"

echo -e "${YELLOW}Installing Maven dependencies...${NC}"
mvn clean install -DskipTests > /dev/null 2>&1

echo -e "${YELLOW}Executing Selenium tests...${NC}"
mvn test

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ Selenium tests completed successfully${NC}"
    SELENIUM_STATUS="PASSED"
else
    echo -e "${RED}✗ Selenium tests failed${NC}"
    SELENIUM_STATUS="FAILED"
fi

echo ""

##############################################################################
# Step 4: Run Cypress Tests
##############################################################################
echo -e "${BLUE}[Step 4/7] Running Cypress E2E Tests...${NC}"

cd "$BASE_DIR/cypress"

echo -e "${YELLOW}Installing Cypress dependencies...${NC}"
npm install > /dev/null 2>&1

echo -e "${YELLOW}Executing Cypress tests...${NC}"
npm run test

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ Cypress tests completed successfully${NC}"
    CYPRESS_STATUS="PASSED"
else
    echo -e "${RED}✗ Cypress tests failed${NC}"
    CYPRESS_STATUS="FAILED"
fi

echo ""

##############################################################################
# Step 5: Run JMeter Load Tests
##############################################################################
echo -e "${BLUE}[Step 5/7] Running JMeter Load Tests...${NC}"

cd "$BASE_DIR/jmeter"

# Check if JMeter is installed
if command -v jmeter &> /dev/null; then
    echo -e "${YELLOW}Executing JMeter load tests...${NC}"
    
    mkdir -p results
    
    jmeter -n -t ExpenseTracker_LoadTest.jmx \
           -l results/results_$TIMESTAMP.jtl \
           -e -o results/html-report-$TIMESTAMP
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ JMeter tests completed successfully${NC}"
        JMETER_STATUS="PASSED"
    else
        echo -e "${RED}✗ JMeter tests failed${NC}"
        JMETER_STATUS="FAILED"
    fi
else
    echo -e "${YELLOW}⚠ JMeter not found, skipping load tests${NC}"
    JMETER_STATUS="SKIPPED"
fi

echo ""

##############################################################################
# Step 6: Generate Test Summary
##############################################################################
echo -e "${BLUE}[Step 6/7] Generating Test Execution Summary...${NC}"

cd "$BASE_DIR"

SUMMARY_FILE="TEST_EXECUTION_SUMMARY_$TIMESTAMP.txt"

cat > "$SUMMARY_FILE" << EOF
╔════════════════════════════════════════════════════════╗
║   EXPENSE TRACKER - TEST EXECUTION SUMMARY             ║
╚════════════════════════════════════════════════════════╝

Execution Date: $(date)
Timestamp: $TIMESTAMP

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
TEST RESULTS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

1. Selenium POM Tests:        $SELENIUM_STATUS
   - Report: selenium-pom/reports/ExtentReport_*.html
   - Screenshots: selenium-pom/screenshots/
   - Logs: selenium-pom/logs/automation.log

2. Cypress E2E Tests:          $CYPRESS_STATUS
   - Report: cypress/cypress/reports/mochawesome.html
   - Screenshots: cypress/cypress/screenshots/
   - Videos: cypress/cypress/videos/

3. JMeter Load Tests:          $JMETER_STATUS
   - Report: jmeter/results/html-report-$TIMESTAMP/index.html
   - Results: jmeter/results/results_$TIMESTAMP.jtl

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
DOCUMENTATION
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

- Test Framework README: testing-framework/README.md
- Quick Start Guide: testing-framework/QUICK_START.md
- Traceability Matrix: testing-framework/reports/Traceability_Matrix.md
- Defect Report: testing-framework/defects/Defect_Report_Template.md

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
APPLICATION LOGS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

- Backend Log: server_$TIMESTAMP.log
- Frontend Log: client_$TIMESTAMP.log

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

EOF

echo -e "${GREEN}✓ Summary generated: $SUMMARY_FILE${NC}"
cat "$SUMMARY_FILE"

echo ""

##############################################################################
# Step 7: Cleanup
##############################################################################
echo -e "${BLUE}[Step 7/7] Cleanup Options${NC}"

read -p "Do you want to stop the application servers? (y/n): " -n 1 -r
echo ""

if [[ $REPLY =~ ^[Yy]$ ]]; then
    echo -e "${YELLOW}Stopping application servers...${NC}"
    
    if [ -f "$APP_DIR/backend.pid" ]; then
        kill $(cat "$APP_DIR/backend.pid") 2>/dev/null
        rm "$APP_DIR/backend.pid"
        echo -e "${GREEN}✓ Backend stopped${NC}"
    fi
    
    if [ -f "$APP_DIR/frontend.pid" ]; then
        kill $(cat "$APP_DIR/frontend.pid") 2>/dev/null
        rm "$APP_DIR/frontend.pid"
        echo -e "${GREEN}✓ Frontend stopped${NC}"
    fi
    
    # Kill any remaining node processes
    pkill -f "node.*index.js" 2>/dev/null
    pkill -f "react-scripts start" 2>/dev/null
else
    echo -e "${YELLOW}⚠ Application servers left running${NC}"
fi

echo ""

##############################################################################
# Final Status
##############################################################################
echo -e "${BLUE}╔════════════════════════════════════════════════════════╗${NC}"
echo -e "${BLUE}║   TEST EXECUTION COMPLETED                             ║${NC}"
echo -e "${BLUE}╚════════════════════════════════════════════════════════╝${NC}"
echo ""

# Overall status
if [[ "$SELENIUM_STATUS" == "PASSED" && "$CYPRESS_STATUS" == "PASSED" && ( "$JMETER_STATUS" == "PASSED" || "$JMETER_STATUS" == "SKIPPED" ) ]]; then
    echo -e "${GREEN}✓✓✓ ALL TESTS PASSED ✓✓✓${NC}"
    exit 0
else
    echo -e "${RED}✗✗✗ SOME TESTS FAILED ✗✗✗${NC}"
    exit 1
fi
