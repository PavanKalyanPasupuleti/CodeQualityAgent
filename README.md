# CodeQualityAgent

A Java-based static code analyzer project.

## Features

* Method length checking
* Empty line detection
* Long line detection
* Rule-based architecture

## Technologies Used

* Java
* OOP
* File Handling
* Interfaces

## Project Structure

src/
├── Main.java
└── com/quality
├── engine
│ └── Scanner.java
└── rules
├── Rule.java
├── MethodLengthRule.java
├── EmptyLineRule.java
└── LongLineRule.java

## How to Compile

```bash
javac -d bin src/Main.java src/com/quality/engine/*.java src/com/quality/rules/*.java
```

## How to Run

```bash
java -cp bin Main
```

## Author

Pavan Kalyan
