# REST Assured API Automation Framework

## Project Overview

This project demonstrates API automation testing using **Java, REST Assured, and JUnit 5**.

It provides a reusable API automation framework covering positive and negative test scenarios for REST APIs. The framework validates HTTP methods, status codes, JSON response bodies, JSON schemas, query parameters, path parameters, and response times.

The project uses the public [JSONPlaceholder API](https://jsonplaceholder.typicode.com/) as its test API.

## Technologies Used

- Java
- REST Assured
- JUnit 5
- Maven
- Hamcrest Matchers
- JSON Schema Validator
- Git and GitHub
- GitHub Actions
- Eclipse IDE

## Project Structure

```text
rest-assured-practise
├── .github
│   └── workflows
│       └── maven.yml
├── src
│   └── test
│       ├── java
│       │   └── jar
│       │       ├── BaseTest.java
│       │       └── tests
│       │           ├── GetPostTest.java
│       │           ├── CreatePostTest.java
│       │           ├── UpdatePostTest.java
│       │           ├── DeletePostTest.java
│       │           └── AdditionalApiTest.java
│       └── resources
│           └── schemas
│               └── post-schema.json
└── pom.xml
```

## Test Scenarios

| Test Scenario | Description |
|---|---|
| GET Request | Retrieve and validate posts |
| POST Request | Create posts using different test data |
| PUT Request | Update existing posts |
| DELETE Request | Validate delete operations |
| Query Parameters | Filter posts using query parameters |
| Path Parameters | Access resources using path parameters |
| Negative Testing | Validate error responses for invalid requests |
| JSON Schema Validation | Validate response structure against a JSON schema |
| Response Time | Verify API response time |
| Parameterized Testing | Execute tests with multiple input values |

## Framework Implementation

- Created a reusable `BaseTest` class to maintain common request specifications.
- Configured the base URI and JSON content type using `RequestSpecBuilder`.
- Used REST Assured's BDD-style syntax: `given()`, `when()`, and `then()`.
- Implemented GET, POST, PUT, and DELETE API tests.
- Used JUnit 5 parameterized tests with `@CsvSource`, `@ValueSource`, and `@MethodSource`.
- Used Hamcrest matchers for response assertions.
- Implemented JSON response body and JSON Schema validation.
- Added positive and negative API test scenarios.
- Validated response times.
- Implemented request logging for test execution and response logging when validations fail.

## Continuous Integration with GitHub Actions

The project uses **GitHub Actions** to automate test execution.

The workflow is configured to run Maven tests on:

- Push events
- Pull requests
- Manual workflow execution

The workflow checks out the repository, sets up Java, configures Maven dependency caching, and executes the automated test suite.

## How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Allow Maven to download and resolve dependencies.
4. Run the project using Maven with the command:

   ```bash
   mvn clean test
   ```

5. Alternatively, in Eclipse, right-click the project and select **Run As → Maven build...**, then enter `clean test`.
6. Check the test results in the Maven console or JUnit view.

## Test Execution Results

**Latest verified execution: 25 tests passed successfully.**

- Tests Run: 25
- Failures: 0
- Errors: 0
- Skipped: 0
- Build Status: SUCCESS

## Learning Outcomes

Through this project, I gained practical experience in:

- REST API automation using Java and REST Assured.
- Automating HTTP methods: GET, POST, PUT, and DELETE.
- Validating HTTP status codes and JSON response bodies.
- Working with path and query parameters.
- Implementing positive and negative API test scenarios.
- Writing parameterized tests using JUnit 5.
- Performing JSON Schema validation.
- Creating reusable request specifications.
- Implementing request and response logging.
- Running automated tests using Maven.
- Configuring CI test execution using GitHub Actions.

## API Used

[JSONPlaceholder](https://jsonplaceholder.typicode.com/)

**Note:** JSONPlaceholder is a fake online REST API. POST, PUT, and DELETE requests simulate operations and do not permanently modify server data.
