# Setup Instructions
- C:\Users\HP>javac -version
javac 17.0.12

## JDK Version Used
- C:\Users\HP>java -version
java version "17.0.12" 2024-07-16 LTS
Java(TM) SE Runtime Environment (build 17.0.12+8-LTS-286)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.12+8-LTS-286, mixed mode, sharing)

## Installing Java (VS Code)
1. Install the **Extension Pack for Java** (Microsoft) from the VS Code Extensions marketplace.
2. Install a JDK if you don't have one the extension pack will prompt you, or install manually and set `JAVA_HOME`.
3. Verify installation in a terminal:
   ```
   java -version
   javac -version
   ```

## Running "Hello World"
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```
Compile and run from the terminal:
```
javac HelloWorld.java
java HelloWorld

Output: Hello, World!
```
Or in VS Code: open the file and click the "Run" code lens that appears above `main`.

## Running LearnTrack
From the project root:
```
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.Main
```
