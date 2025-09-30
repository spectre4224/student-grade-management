#!/bin/bash

# Student Grade Management System - Demo Script
# This script runs the automated demonstration

echo "=========================================="
echo "  Student Grade Management System"
echo "  AUTOMATED DEMONSTRATION"
echo "=========================================="
echo ""

# Check if Java is installed
if ! command -v javac &> /dev/null; then
    echo "Error: Java compiler (javac) not found!"
    echo "Please install JDK to run this program."
    exit 1
fi

echo "Compiling demo files..."
javac Student.java StudentGradeManagement.java TestDemo.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "Running automated demo..."
    echo "=========================================="
    echo ""
    java TestDemo
else
    echo "✗ Compilation failed!"
    exit 1
fi