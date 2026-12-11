#!/bin/bash

echo "=================================================="
echo "  STARTING EXPENSE TRACKER APPLICATION"
echo "=================================================="
echo ""

# Get the script directory
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
cd "$SCRIPT_DIR"

echo "📂 Current directory: $(pwd)"
echo ""

# Check if package.json exists
if [ ! -f "package.json" ]; then
    echo "❌ ERROR: package.json not found!"
    echo "Make sure you're in the Wallet-sotware-testing folder"
    exit 1
fi

echo "✅ Found package.json"
echo ""
echo "🚀 Starting Backend (Port 5001)..."
echo ""
echo "⚠️  IMPORTANT: Keep this terminal open!"
echo "⚠️  To start frontend, open a NEW terminal and run:"
echo ""
echo "   cd \"$SCRIPT_DIR/client\""
echo "   npm start"
echo ""
echo "=================================================="
echo ""

# Start the backend
npm start
