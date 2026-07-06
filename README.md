# Camel Demo
A simple project to demonstrate Apache Camel integration patterns and routing capabilities.
This repository is intended as a learning resource and starter template for developers exploring Camel in Java.

## Overview
Apache Camel is a powerful integration framework that enables developers to define routing and mediation rules in a variety of domain-specific languages (DSLs).
This demo project showcases:
  1. Basic Camel routes
  2. Message transformation
  3. File and HTTP components
  4. Logging and monitoring

## Tech Stack
1. Java 21
2. Apache Camel
3. Spring Boot
4. Maven

## Project Structure
```
camel-demo/
 ├── src/main/java/com/sandeep/camel/demo/
 │    ├── routes/        # Camel route definitions
 │    ├── processors/    # Custom processors
 │    └── Application.java # Main entry point
 ├── src/main/resources/
 │    └── application.properties
 └── pom.xml / build.gradle
```
## Getting Started
### Prerequisites
1. Install Java 8 or higher
2. Install Maven
3. IntelliJ IDEA or any Java IDE

### Steps
1. Clone the repository:
   ```
   git clone https://github.com/sandeepk-java/camel-demo.git
   cd camel-demo
   ```
2. Build the project:
   ```
   mvn clean install
   ```
3. Run the application:
   ```
   mvn spring-boot:run
   or directly from IntelliJ using the Application class.
   ```
## Features Demonstrated
1. File Routing: Move files from one directory to another.
2. HTTP Integration: Consume and produce REST endpoints.
3. Logging: Track message flow through routes.
4. Transformation: Modify message content using processors.

## Learning Goals
1. Understand Camel’s RouteBuilder DSL
2. Explore components (file, http, timer, etc.)
3. Learn how to integrate Camel with Spring Boot
4. Practice building reusable processors

## Contributing
Contributions are welcome!
1. Fork the repo
2. Create a feature branch
3. Submit a pull request

## License
This project is licensed under the MIT License.
Feel free to use and adapt it for your learning or projects.
