# Labcrop API Test Automation

A comprehensive REST API testing framework using Cucumber BDD, REST Assured, and Java.

## Project Structure

```
src/test/java/
├── features/
│   └── api.feature                 # Gherkin BDD scenarios
├── stepdefinitions/
│   ├── ApiSteps.java              # Step definitions for API scenarios
│   └── Hooks.java                 # Before/After hooks for test setup/teardown
├── runners/
│   └── TestRunner.java            # Cucumber test runner
├── utils/
│   ├── ApiClient.java             # REST API client utilities
│   ├── PayloadBuilder.java        # Helper to build test payloads
│   └── TestBase.java              # Base test configuration
└── payload/
    ├── OrderPayload.java          # Order payload POJO
    ├── Customer.java              # Customer information POJO
    ├── Address.java               # Address POJO
    ├── Item.java                  # Item/Product POJO
    ├── Payment.java               # Payment details POJO
    └── Shipping.java              # Shipping information POJO
```

## Prerequisites

- Java 8 or higher
- Maven 3.6.0 or higher

## Dependencies

- **Cucumber**: 7.14.0 - BDD testing framework
- **REST Assured**: 5.3.2 - REST API testing library
- **JUnit**: 4.13.2 - Testing framework
- **Jackson**: 2.15.2 - JSON processing
- **Selenium**: 4.10.0 - Web automation (optional for future enhancements)

## Installation

1. Clone/download the project
2. Navigate to the project directory
3. Run Maven clean install:
   ```bash
   mvn clean install
   ```

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run specific test runner:
```bash
mvn test -Dtest=TestRunner
```

### Generate HTML reports:
```bash
mvn clean test
```
Reports will be generated in `target/cucumber-report.html`

## Test Scenarios

### 1. GET Request - Retrieve Sample Data
- **Endpoint**: https://echo.free.beeceptor.com/sample-request?author=beeceptor
- **Validations**:
  - Response status code is 200
  - Response contains 'path' field
  - Response contains 'ip' field
  - Response contains headers

### 2. POST Request - Submit Order
- **Endpoint**: http://echo.free.beeceptor.com/sample-request?author=beeceptor
- **Payload**: Complete order with customer, items, payment, and shipping details
- **Validations**:
  - Response status code is 200
  - Response contains customer name "Jane Smith"
  - Response contains customer email "janesmith@example.com"
  - Response contains payment method "credit_card"
  - Response contains payment amount "111.97"
  - Response contains product "Wireless Headphones"
  - Response contains order status "processing"

## API Classes

### ApiClient
Main API client class with methods for:
- Setting endpoints and URIs
- Adding query parameters and headers
- Sending GET/POST/PUT/DELETE requests
- Extracting and validating response data
- Checking for field and header presence

### PayloadBuilder
Helper class to build sample order payloads with:
- Customer information
- Nested address details
- Multiple items/products
- Payment details
- Shipping information

### Hooks
Cucumber hooks for:
- Test setup (@Before)
- Test cleanup (@After)

## Writing New Tests

1. **Add Gherkin Scenario** in `api.feature`
2. **Implement Step Definitions** in `ApiSteps.java`
3. **Use PayloadBuilder** for test data if needed
4. **Run Tests** with Maven

## Example Feature File

```gherkin
Feature: API Testing with Beeceptor

  Scenario: GET Request
    Given I set the GET endpoint as "https://echo.free.beeceptor.com/sample-request"
    And I add query parameter "author" with value "beeceptor"
    When I send a GET request
    Then the response status code should be 200
    And the response should contain field "path"
```

## Reports

Test reports are generated in multiple formats:
- **HTML Report**: `target/cucumber-report.html`
- **JSON Report**: `target/cucumber-report.json`
- **XML Report**: `target/cucumber-report.xml`

## Best Practices

- Use PayloadBuilder for consistent test data
- Keep step definitions simple and focused
- Use descriptive Gherkin language
- Add proper assertions and error messages
- Reset API client state between tests (handled by Hooks)

## Troubleshooting

### Tests not found
- Ensure TestRunner class is in `runners` package
- Check that feature files are in `features` folder
- Verify glue path in @CucumberOptions

### Dependencies not downloading
```bash
mvn clean install -U
```

### Port already in use
The API client doesn't bind to a specific port, so this shouldn't be an issue. If needed, modify TestBase configuration.

## Future Enhancements

- Add Selenium for UI testing
- Integrate with CI/CD pipelines
- Add performance testing
- Add database validation
- Add authentication/security testing
