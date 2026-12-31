# Java study projects

A collection of desktop application examples. The source files are nested under `Java-Snake-Game-master/`.

| Example | Where to start |
| --- | --- |
| Snake | Read the [ZetCode tutorial](https://zetcode.com/javagames/snake/) and the [included README](Java-Snake-Game-master/README.md). See [Snake.java](Java-Snake-Game-master/src/com/zetcode/Snake.java) for the entry point and [Board.java](Java-Snake-Game-master/src/com/zetcode/Board.java) for game logic. |
| ISP management | Open the [Java sources and form layouts](Java-Snake-Game-master/ISP-Java-master/src). They cover plans, customers, employees and complaints. |

The examples have separate license files for [Snake](Java-Snake-Game-master/LICENSE) and [ISP management](Java-Snake-Game-master/ISP-Java-master/LICENSE). Review the source before using any bundled build artifacts.

## Run Snake from source

Use a JDK and a graphical desktop. From the repository root on Linux or macOS, run

```sh
cd Java-Snake-Game-master
javac -d out src/com/zetcode/Board.java src/com/zetcode/Snake.java
java -cp "out:src" com.zetcode.Snake
```

On Windows use `java -cp "out;src" com.zetcode.Snake`. The `src` classpath entry supplies the three sprites. When packaging a JAR, include the `resources` directory at its root. Use the arrow keys to turn.

## Check the ISP clock

The date and time test runs without a database, graphical desktop or third-party JARs. Run it from the repository root with JDK 8 or later.

```sh
cd Java-Snake-Game-master/ISP-Java-master
mkdir -p out
javac -d out src/FormClock.java test/FormClockTest.java
java -Djava.awt.headless=true -cp out FormClockTest
```

Compiling the complete legacy ISP example also requires MySQL Connector/J and rs2xml on the classpath. Use an isolated development database for any manual testing.
