#!/bin/bash
# ============================================================
# FoodExpress Build Script
# TechNova Solutions
# ============================================================

set -e  # Exit on any error

echo "============================================"
echo "  FoodExpress Build Script"
echo "  Version: 1.0.0"
echo "============================================"

# Check prerequisites
echo "Checking prerequisites..."

if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17+."
    exit 1
fi

if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven 3.8+."
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | head -n 1 | awk -F '"' '{print $2}')
echo "✅ Java version: $JAVA_VERSION"
echo "✅ Maven version: $(mvn --version | head -n 1)"

echo ""
echo "Step 1/4: Cleaning previous build..."
mvn clean -q
echo "✅ Clean complete"

echo ""
echo "Step 2/4: Compiling source code..."
mvn compile -q
echo "✅ Compilation successful"

echo ""
echo "Step 3/4: Running unit tests..."
mvn test -q
echo "✅ All tests passed"

echo ""
echo "Step 4/4: Packaging application..."
mvn package -DskipTests -q
echo "✅ Package created: target/foodexpress-1.0.0-SNAPSHOT.jar"

echo ""
echo "============================================"
echo "  ✅ BUILD SUCCESSFUL!"
echo "  Run with: java -jar target/foodexpress-1.0.0-SNAPSHOT.jar"
echo "============================================"
