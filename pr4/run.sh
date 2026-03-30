#!/bin/bash

# Compile and run the Customer GUI application

cd /home/sumeet/NetBeansProjects/pr4/src/main/java

# Compile
echo "Compiling..."
javac -cp ".:../../../lib/mysql-connector-j-9.5.0.jar" com/mycompany/pr4/*.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Running application..."
    java -cp ".:../../../lib/mysql-connector-j-9.5.0.jar" com.mycompany.pr4.CustomerGUI
else
    echo "Compilation failed!"
fi
