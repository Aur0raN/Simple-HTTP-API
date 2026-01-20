# Greeting Service

A simple Java Spring Boot REST API that greets users based on the first letter of their name.

## What This Application Does

This service provides a single REST endpoint `/hello-world` that:
- Returns a greeting message for names starting with **A-M** (first half of alphabet)
- Returns an error response for names starting with **N-Z** (second half of alphabet)
- Returns an error for missing or empty name parameters

## Prerequisites

- Java 21 or higher
- Maven 3.9+ (or use the included Maven wrapper)

## How to Run the Application

### Using Maven Wrapper (Recommended)

**On Windows:**
```bash
mvnw.cmd spring-boot:run
```

**On Linux/Mac:**
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

### Using Installed Maven

```bash
mvn spring-boot:run
```
### Docker (Optional)
### Using Docker Compose

1. Build and start the service:
```bash
docker-compose up --build
```

2. The service will be available at `http://localhost:8080`

3. To run in detached mode:
```bash
docker-compose up -d
```

4. To stop the service:
```bash
docker-compose down
```

## How to Test the Application

### Manual Testing with cURL

**Success response (names A-M):**
```bash
curl "http://localhost:8080/hello-world?name=Alice"
```
Response:
```json
{
  "message": "Hello Alice"
}
```

**Error response (names N-Z):**
```bash
curl "http://localhost:8080/hello-world?name=Nancy"
```
Response:
```json
{
  "error": "Invalid Input"
}
```

**Error response (missing name):**
```bash
curl "http://localhost:8080/hello-world"
```
Response:
```json
{
  "error": "Invalid Input"
}
```

### Manual Testing with Browser

Simply navigate to:
- Success: `http://localhost:8080/hello-world?name=Alice`
- Error: `http://localhost:8080/hello-world?name=Nancy`

## How to Run Maven Tests

This project uses the Spock Framework (Groovy-based BDD testing) for comprehensive testing.

### Run All Tests


```bash
./mvnw clean test
```



### Run Specific Test Classes

**Run only service tests:**
```bash
mvnw.cmd test -Dtest=GreetingServiceSpec
```

**Run only controller tests:**
```bash
mvnw.cmd test -Dtest=GreetingControllerSpec
```

### View Test Results

After running tests, reports are generated in:
- `target/surefire-reports/` - Detailed test reports
- Console output shows test execution summary

## What's Included

### Source Code Structure
```
src/
├── main/java/com/shezan/assessment/
│   ├── AssessmentApplication.java     # Main Spring Boot application
│   ├── controller/
│   │   └── GreetingController.java    # REST endpoint handler
│   ├── service/
│   │   └── GreetingService.java       # Business logic for greeting validation
│   └── model/
│       ├── GreetingResult.java        # Result wrapper
│       ├── SuccessResponse.java       # Success response model
│       └── ErrorResponse.java         # Error response model
└── test/groovy/com/shezan/assessment/
    └── service/
        └── GreetingServiceSpec.groovy     # Unit tests
```

### Test Coverage

**Unit Tests** (`GreetingServiceSpec.groovy`):
- Name validation logic
- First letter checking (A-M vs N-Z)
- Name capitalization
- Edge cases: null, empty, whitespace, special characters

## Assumptions Made

1. **Name Validation**: The first letter check is case-insensitive (both "alice" and "Alice" are treated the same)

2. **Input Sanitization**: Names are trimmed and capitalized before processing (e.g., " alice " becomes "Alice")

3. **Empty Input Handling**: Both missing parameters and empty strings are treated as invalid input

4. **Special Characters**: Names with numbers or special characters at the start are treated as invalid

5. **Single Name Only**: The service expects a single name parameter, not full names


## Technology Stack

- **Java 21** - Programming language
- **Spring Boot 4.0.1** - Application framework
- **Maven** - Build and dependency management
- **Lombok** - Reduces boilerplate code
- **Spock Framework 2.3** - Testing framework
- **Groovy 4.0** - Testing DSL language

## Troubleshooting

### Port Already in Use
If port 8080 is in use, run on a different port:
```bash
mvnw.cmd spring-boot:run -Dspring-boot.run.arguments=--server.port=9090
```

### Java Version Issues
Verify Java 21 is installed:
```bash
java -version
```

### Build Issues
Clean and rebuild:
```bash
mvnw.cmd clean install
```
