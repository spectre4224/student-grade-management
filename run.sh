#!/bin/bash

# Student Grade Management System - Run Script
# This script compiles and runs the program

echo "=========================================="
echo "  Student Grade Management System"
echo "=========================================="
echo ""

# Check if Java is installed
if ! command -v javac &> /dev/null; then
    echo "Error: Java compiler (javac) not found!"
    echo "Please install JDK to run this program."
    exit 1
fi

echo "Step 1: Compiling Java files..."
javac Student.java StudentGradeManagement.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "Step 2: Running the program..."
    echo "=========================================="
    echo ""
    java StudentGradeManagement
else
    echo "✗ Compilation failed!"
    echo "Please check for errors in the source code."
    exit 1
fi