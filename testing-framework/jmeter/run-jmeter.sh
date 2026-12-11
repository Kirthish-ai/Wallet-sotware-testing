#!/bin/bash

echo "=================================================="
echo "  JMeter Load Test Execution"
echo "=================================================="
echo ""

# Check if application is running
echo "🔍 Checking if application is running..."
echo ""

# Check backend
if curl -s http://localhost:5001/api >/dev/null 2>&1; then
    echo "✅ Backend is running on port 5001"
else
    echo "❌ Backend is NOT running on port 5001"
    echo ""
    echo "⚠️  Please start the backend first:"
    echo "   Terminal 1: cd to project root and run 'npm start'"
    echo ""
    exit 1
fi

# Check frontend
if curl -s http://localhost:3000 >/dev/null 2>&1; then
    echo "✅ Frontend is running on port 3000"
else
    echo "⚠️  Frontend is NOT running on port 3000"
    echo "   (This is optional for JMeter, but recommended)"
fi

echo ""
echo "=================================================="
echo ""

# Create results directory
echo "📁 Creating results directory..."
mkdir -p results
echo "✅ Results directory ready"
echo ""

# Run JMeter
echo "🚀 Starting JMeter load tests..."
echo ""
echo "⏱️  This will take about 1-2 minutes..."
echo ""
echo "Testing:"
echo "  • 50 registration requests (10 users × 5 loops)"
echo "  • 200 login requests (20 users × 10 loops)"
echo "  • 150 add expense requests (15 users × 10 loops)"
echo ""
echo "=================================================="
echo ""

jmeter -n -t ExpenseTracker_LoadTest.jmx \
       -l results/results.jtl \
       -e -o results/html-report-$(date +%Y%m%d_%H%M%S)

if [ $? -eq 0 ]; then
    echo ""
    echo "=================================================="
    echo "✅ JMeter tests completed successfully!"
    echo "=================================================="
    echo ""
    echo "📊 Opening HTML report..."
    
    # Find the latest html-report directory
    LATEST_REPORT=$(ls -td results/html-report-* 2>/dev/null | head -1)
    
    if [ -n "$LATEST_REPORT" ]; then
        open "$LATEST_REPORT/index.html"
        echo "✅ Report opened in browser"
        echo ""
        echo "Report location:"
        echo "  $LATEST_REPORT/index.html"
    else
        echo "⚠️  Could not find report directory"
    fi
else
    echo ""
    echo "=================================================="
    echo "❌ JMeter tests failed"
    echo "=================================================="
    echo ""
    echo "Check the error messages above for details."
fi

echo ""
echo "=================================================="
