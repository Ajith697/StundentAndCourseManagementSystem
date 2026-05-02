# JVM Basics

## What is JDK, JRE, and JVM?

**JVM (Java Virtual Machine)** is the engine that actually runs Java programs. It reads compiled Java bytecode and executes it on the host operating system. The JVM is what makes Java platform-independent — it acts as a translator between the bytecode and the specific hardware/OS you are running on.

**JRE (Java Runtime Environment)** is a package that contains the JVM plus the standard Java libraries (like 'java.util', 'java.io', etc.). If you only want to *run* a Java application (not write or compile one), you need the JRE.

**JDK (Java Development Kit)** is the full toolkit for *developing* Java applications. It includes the JRE (and therefore the JVM), plus the compiler ('javac'), the debugger, and other developer tools. If you are writing Java code, you need the JDK.

'''
JDK
 └── JRE
      └── JVM
'''

---

## What is Bytecode?

When you write Java source code ('.java' files) and compile it with 'javac', the compiler does NOT produce machine code for a specific CPU. Instead, it produces **bytecode** — stored in '.class' files.

Bytecode is a compact, intermediate instruction set that the JVM understands. It is neither raw machine code nor human-readable source code. The JVM reads this bytecode and either interprets it or compiles it further to native machine code via its **JIT (Just-In-Time) compiler** at runtime.

---

## Write Once, Run Anywhere

Because every operating system has its own JVM implementation, the same '.class' bytecode file runs on Windows, macOS, Linux, or any other platform without recompilation. You write the code once, compile it once, and the appropriate JVM on each platform takes care of the rest.

This is the core promise of Java: **"Write Once, Run Anywhere."** The developer does not need to worry about CPU architecture or OS-level differences — the JVM abstracts all of that away.
