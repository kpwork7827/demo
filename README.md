# Dummy Email Java Project

A simple Java project that simulates sending an email. It does not connect to a real SMTP server, so it is safe for demos, CI/CD testing, and Jenkins pipeline practice.

## Project Structure

```text
dummy-email-java/
├── README.md
├── pom.xml
└── src/main/java/com/example/email/
    ├── App.java
    ├── DummyEmailSender.java
    └── EmailMessage.java
```

## Requirements

- Java 17+
- Maven 3.8+

## Run

```bash
mvn clean package
java -jar target/dummy-email-java-1.0.0.jar
```

## Run With Custom Email Values

```bash
java -jar target/dummy-email-java-1.0.0.jar sender@example.com receiver@example.com "Hello" "This is a dummy email"
```