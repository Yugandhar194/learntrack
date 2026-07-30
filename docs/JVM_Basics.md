# JVM Basics.

## JDK vs JRE vs JVM
- JVM (Java Virtual Machine): the engine that actually runs Java bytecode. It's what makes Java "write once, run anywhere" every platform has its own JVM implementation, but they all understand the same bytecode format.

- JRE (Java Runtime Environment): the JVM plus the standard class libraries needed to run Java programs. If you only want to run compiled Java apps (not write your own), the JRE is enough.

- JDK (Java Development Kit): the JRE plus development tools like javac (the compiler), javadoc, and debugging tools. You need the JDK to compile and build Java projects like this one.

## What is Bytecode?
When you compile a `.java` file with `javac`, it doesn't produce machine code directly. Instead, it produces `.class` files containing bytecode  a platform-independent intermediate representation. The JVM on any given machine then reads that bytecode and either interprets it or JIT-compiles it into native machine instructions for that specific CPU/OS.

## "Write Once, Run Anywhere"
Because Java source compiles to bytecode instead of native machine code, the same `.class` file can run unmodified on any platform that has a compatible JVM across platfotms like Windows, macOS, Linux, etc. Only the JVM itself needs to be platform-specific; your compiled application doesn't. This is why LearnTrack, once compiled on one machine, will run identically on any other machine with a JDK/JRE installed.
