Spring Boot CRUD API with Cucumber and TestNG

This project demonstrates a simple Spring Boot REST API tested with Cucumber (BDD), TestNG, and RestAssured.
It implements basic CRUD operations and includes both positive and negative test scenarios.

Features
Spring Boot REST API with endpoints:
GET /api/greeting → returns "Hello, World!" or "Hello, {name}!"
POST /api/greeting → creates a new greeting with an auto-incremented ID
PUT /api/greeting/{id} → updates an existing greeting
DELETE /api/greeting/{id} → deletes an existing greeting
Error handling with ResponseEntity and HttpStatus (404 Not Found for invalid IDs).
Cucumber + TestNG for behavior-driven testing.
RestAssured for sending HTTP requests in test steps

Technologies
Spring Boot – REST API development
Gradle – build and dependency management
Cucumber (BDD) – feature-based test scenarios
TestNG – test runner framework
RestAssured – HTTP request testing library

Run the Application
.\gradlew.bat bootRun

Open in browser:
http://localhost:8080/api/greeting
http://localhost:8080/api/greeting?name=Asli

Run the Tests
.\gradlew.bat test

Tests cover
Default and custom greetings
Create greeting (POST)
Update greeting (PUT)
Delete greeting (DELETE)
Negative cases (non-existing IDs return 404 Not Found)



