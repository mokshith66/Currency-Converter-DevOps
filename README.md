
# Currency Converter - DevOps

## Project Overview

A Java-based console application for converting amounts between supported currencies.

This project demonstrates DevOps practices using Maven, JUnit, Jenkins, SonarQube, Docker, and GitHub Actions.

## Technologies Used

- Java 25
- Apache Maven
- JUnit 5
- Git and GitHub
- Jenkins
- SonarQube
- Docker
- GitHub Actions

## Features

- Menu-driven currency conversion.
- Conversion between supported currencies.
- Automated unit testing.
- Maven build and packaging.
- CI/CD pipeline automation.
- Static code quality analysis.
- Docker containerization.

## Project Structure

```text
Currency-Converter-DevOps/
├── src/
│   ├── main/
│   └── test/
├── pom.xml
├── Dockerfile
├── Jenkinsfile
└── README.md
```

## Prerequisites

- Java JDK 25
- Apache Maven
- Git
- Docker Desktop

## Build

```bash
mvn clean compile
```

## Run Unit Tests

```bash
mvn test
```

## Package

```bash
mvn clean package
```

The generated JAR file is available in the `target/` directory.

## Run Application

```bash
java -jar target/currency-converter.jar
```

## Docker

Build the Docker image:

```bash
docker build -t currency-converter:latest .
```

Run the container:

```bash
docker run --rm -it currency-converter:latest
```

## CI/CD

- GitHub Actions automates Maven build and verification.
- Jenkins automates compilation, testing, packaging, and Docker image creation.
- SonarQube performs static code quality analysis.
- Docker packages the application into a container image.

## Team Contributions

The project is developed collaboratively using Git and GitHub feature branches and pull requests.

## Repository

https://github.com/mokshith66/Currency-Converter-DevOps
