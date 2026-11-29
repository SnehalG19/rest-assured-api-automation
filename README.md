# REST Assured API Automation Framework

## Project Overview

This project demonstrates API automation testing using Java, REST Assured, and JUnit 5.

It covers positive and negative API test scenarios, HTTP methods, response validation, query parameters, path parameters, and response-time validation.

The project uses the public [JSONPlaceholder API](https://jsonplaceholder.typicode.com/) for testing.

## Technologies Used

- Java
- REST Assured 6.3.0
- JUnit 5
- Maven
- Hamcrest Matchers
- Eclipse IDE

## Project Structure

```text
rest-assured-practice
├── src
│   └── test
│       └── java
│           └── jar
│               ├── BaseTest.java
│               └── FirstApiTest.java
└── pom.xml
```

## Test Scenarios

| Test Scenario | Description |
|---|---|
| GET Request | Retrieve a post using its ID |
| POST Request | Create a new post |
| PUT Request | Update an existing post |
| DELETE Request | Delete a post |
| Query Parameter | Filter posts using userId |
| Negative Testing | Verify 404 response for an invalid post ID |
| Response Time | Validate that the response time is below 5 seconds |

## Framework Implementation

- Created a reusable `BaseTest` class.
- Configured the base URI using `RequestSpecBuilder`.
- Used REST Assured's BDD-style syntax: `given()`, `when()`, and `then()`.
- Used JUnit 5 for test execution.
- Used Hamcrest matchers for response validation.
- Used path parameters and query parameters for API requests.

## How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Allow Maven to download and resolve dependencies.
4. Open `FirstApiTest.java`.
5. Right-click and select **Run As → JUnit Test**.
6. Check the JUnit tab for execution results.

## Test Execution Results

**Latest execution: 7 test cases passed successfully.**

The test suite covers GET, POST, PUT, DELETE, query parameter validation, negative testing, and response-time validation.

## Learning Outcomes

Through this project, I gained practical experience in:

- REST API automation using REST Assured.
- Automating HTTP methods (GET, POST, PUT, DELETE).
- Validating HTTP status codes.
- Validating JSON response bodies.
- Working with path and query parameters.
- Implementing negative API test scenarios.
- Reusing request specifications.
- Measuring API response time.
- Executing automated tests using JUnit 5 and Maven.

## API Used

[JSONPlaceholder](https://jsonplaceholder.typicode.com/)

**Note:** JSONPlaceholder is a fake online REST API. POST, PUT, and DELETE requests simulate operations and do not permanently modify server data.