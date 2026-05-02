# Setup Instructions

## JDK Version

This project uses **JDK 17** (LTS).

To verify your installation:

'''bash
java -version
javac -version
'''

Expected output (example):
'''
java version "17.0.x" ...
javac 17.0.x
'''

---

## Install JDK

### macOS (using Homebrew)
'''bash
brew install openjdk@17
'''

### Windows
Download from: https://adoptium.net/ and run the installer.

### Linux (Ubuntu/Debian)
'''bash
sudo apt install openjdk-17-jdk
'''

---

## Hello World Verification

Create a file 'HelloWorld.java':

'''java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
'''

Compile and run:
'''bash
javac HelloWorld.java
java HelloWorld
'''

Expected output:
'''
Hello, World!
'''

---

## Compile & Run LearnTrack

From the 'OOPsAssignment/' root directory:

'''bash
# Step 1 — collect all .java files
find src -name "*.java" -print > sources.txt

# Step 2 — compile into the out/ directory
javac -d out @sources.txt

# Step 3 — run
java -cp out com.airtribe.learntrack.Main
'''
