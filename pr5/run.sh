#!/bin/bash

# Compile and run the Category Tree Printer

cd /home/sumeet/NetBeansProjects/pr5/src/main/java

# Compile
echo "Compiling..."
javac -cp ".:../../../lib/mysql-connector-j-9.5.0.jar" com/mycompany/pr5/*.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Running application..."
    echo ""
    java -cp ".:../../../lib/mysql-connector-j-9.5.0.jar" com.mycompany.pr5.CategoryTreePrinter
else
    echo "Compilation failed!"
fi
