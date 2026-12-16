Java Snake Game

Project Description

This project is a simple GUI-based Snake Game developed using Java. The player controls the snake using keyboard arrow keys and collects food to increase the score.

Technologies Used

- Java 17
- Apache Maven
- Git and GitHub
- Jenkins
- Java Swing

Features

- Graphical user interface (GUI)
- Snake movement using arrow keys
- Food collection
- Score tracking
- Game Over functionality
- Restart option

Project Structure

Java-Snake-Game/
├── pom.xml
├── Jenkinsfile
└── src/
    ├── main/java/com/example/snake/
    │   ├── SnakeGame.java
    │   └── GamePanel.java
    └── test/java/com/example/snake/
        └── SnakeGameTest.java

Maven Build Commands

Validate the project:

mvn validate

Compile the source code:

mvn compile

Run tests:

mvn test

Package the application:

mvn package

Run the Application

java -jar target/snake-game-1.0.0.jar

Jenkins CI Pipeline

Jenkins automates the following stages:

1. Checkout source code from GitHub.
2. Validate the Maven project.
3. Compile Java source code.
4. Execute test cases.
5. Package the application into a JAR file.
6. Archive the generated artifact.

Build Artifact

target/snake-game-1.0.0.jar

Author

Java Snake Game Project
