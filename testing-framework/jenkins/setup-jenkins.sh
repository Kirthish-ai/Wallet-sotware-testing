#!/bin/bash

echo "=================================================="
echo "  JENKINS PIPELINE SETUP FOR EXPENSE TRACKER"
echo "=================================================="
echo ""

# Jenkins job directory
JOB_NAME="Expense-Tracker-Testing"
JENKINS_JOBS_DIR="$HOME/.jenkins/jobs"
JOB_DIR="$JENKINS_JOBS_DIR/$JOB_NAME"

# Create job directory
echo "📁 Creating Jenkins job directory..."
mkdir -p "$JOB_DIR"

# Copy configuration
echo "📋 Copying job configuration..."
cp "$(dirname "$0")/job-config-local.xml" "$JOB_DIR/config.xml"

# Reload Jenkins configuration
echo "🔄 Restarting Jenkins to load new configuration..."
brew services restart jenkins

echo ""
echo "✅ Jenkins job created successfully!"
echo ""
echo "=================================================="
echo "  NEXT STEPS:"
echo "=================================================="
echo ""
echo "1. Wait 10-15 seconds for Jenkins to fully restart"
echo ""
echo "2. Open Jenkins in browser:"
echo "   open http://localhost:8080/job/Expense-Tracker-Testing"
echo ""
echo "3. Make sure your application is running:"
echo "   - Backend on port 5001"
echo "   - Frontend on port 3000"
echo ""
echo "4. Click 'Build with Parameters'"
echo "   - TEST_SUITE: all"
echo "   - BROWSER: chrome"
echo "   - Click 'Build'"
echo ""
echo "=================================================="
