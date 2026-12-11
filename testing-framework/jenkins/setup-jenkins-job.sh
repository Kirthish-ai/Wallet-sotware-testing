#!/bin/bash

##############################################
# Jenkins Job Setup Script
# Creates the Expense Tracker Testing Pipeline
##############################################

set -e  # Exit on error

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Configuration
JENKINS_URL="http://localhost:8080"
JOB_NAME="Expense-Tracker-Testing"
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
CONFIG_FILE="$SCRIPT_DIR/job-config.xml"

echo -e "${BLUE}=========================================${NC}"
echo -e "${BLUE}  Jenkins Job Setup Script${NC}"
echo -e "${BLUE}=========================================${NC}"
echo ""

# Check if Jenkins is running
echo -e "${YELLOW}[1/5]${NC} Checking Jenkins status..."
if ! curl -s -o /dev/null -w "%{http_code}" "$JENKINS_URL" > /dev/null 2>&1; then
    echo -e "${RED}✗ Jenkins is not running at $JENKINS_URL${NC}"
    echo -e "${YELLOW}Start Jenkins first:${NC}"
    echo "  brew services start jenkins"
    exit 1
fi
echo -e "${GREEN}✓ Jenkins is running${NC}"
echo ""

# Check if job config exists
echo -e "${YELLOW}[2/5]${NC} Checking job configuration file..."
if [ ! -f "$CONFIG_FILE" ]; then
    echo -e "${RED}✗ Config file not found: $CONFIG_FILE${NC}"
    exit 1
fi
echo -e "${GREEN}✓ Job configuration found${NC}"
echo ""

# Create Jenkins job directory
echo -e "${YELLOW}[3/5]${NC} Creating Jenkins job..."
JENKINS_HOME="$HOME/.jenkins"
JOB_DIR="$JENKINS_HOME/jobs/$JOB_NAME"

if [ -d "$JOB_DIR" ]; then
    echo -e "${YELLOW}⚠ Job already exists: $JOB_NAME${NC}"
    read -p "Do you want to overwrite it? (y/n): " -n 1 -r
    echo
    if [[ ! $REPLY =~ ^[Yy]$ ]]; then
        echo -e "${BLUE}Setup cancelled${NC}"
        exit 0
    fi
    echo -e "${YELLOW}Removing existing job...${NC}"
    rm -rf "$JOB_DIR"
fi

# Create job directory structure
mkdir -p "$JOB_DIR"
cp "$CONFIG_FILE" "$JOB_DIR/config.xml"
echo -e "${GREEN}✓ Job directory created${NC}"
echo ""

# Reload Jenkins configuration
echo -e "${YELLOW}[4/5]${NC} Reloading Jenkins configuration..."
if curl -X POST "$JENKINS_URL/reload" -s -o /dev/null; then
    echo -e "${GREEN}✓ Jenkins configuration reloaded${NC}"
else
    echo -e "${YELLOW}⚠ Could not reload automatically${NC}"
    echo -e "${YELLOW}Please reload manually:${NC}"
    echo "  1. Go to: $JENKINS_URL/safeRestart"
    echo "  2. Click 'Restart'"
fi
echo ""

# Wait a moment for Jenkins to reload
echo -e "${YELLOW}Waiting for Jenkins to reload...${NC}"
sleep 3
echo ""

# Verify job creation
echo -e "${YELLOW}[5/5]${NC} Verifying job creation..."
if [ -d "$JOB_DIR" ] && [ -f "$JOB_DIR/config.xml" ]; then
    echo -e "${GREEN}✓ Job created successfully!${NC}"
else
    echo -e "${RED}✗ Job creation failed${NC}"
    exit 1
fi
echo ""

# Success message
echo -e "${GREEN}=========================================${NC}"
echo -e "${GREEN}  ✓ SETUP COMPLETE!${NC}"
echo -e "${GREEN}=========================================${NC}"
echo ""
echo -e "${BLUE}Job Details:${NC}"
echo "  Name: $JOB_NAME"
echo "  URL:  $JENKINS_URL/job/$JOB_NAME"
echo ""
echo -e "${BLUE}Next Steps:${NC}"
echo "  1. Open Jenkins: $JENKINS_URL"
echo "  2. Click on job: $JOB_NAME"
echo "  3. Click 'Build with Parameters'"
echo "  4. Select TEST_SUITE: all"
echo "  5. Click 'Build'"
echo ""
echo -e "${BLUE}Or trigger build from command line:${NC}"
echo "  Open Jenkins URL: ${YELLOW}$JENKINS_URL/job/$JOB_NAME${NC}"
echo ""

# Offer to open Jenkins in browser
read -p "Open Jenkins in browser now? (y/n): " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    open "$JENKINS_URL/job/$JOB_NAME"
    echo -e "${GREEN}✓ Opening Jenkins in browser...${NC}"
fi

echo ""
echo -e "${BLUE}Happy Testing! 🚀${NC}"
