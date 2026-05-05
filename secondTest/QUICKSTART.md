# Quick Start Guide - API Test Automation

## Project Overview
This is a BDD-based REST API testing framework using Cucumber, REST Assured, and Java. It automates API testing for two main scenarios:
1. GET request to Beeceptor sample endpoint
2. POST request with complex order payload

## Project Structure Complete

```
secondTest/
├── pom.xml                          # Maven configuration
├── README.md                         # Full documentation
├── .gitignore                        # Git ignore rules
│
├── src/test/java/
│   ├── features/
│   │   └── api.feature              # Gherkin BDD scenarios (2 scenarios)
│   │
│   ├── stepdefinitions/
│   │   ├── ApiSteps.java            # Step definitions for API tests
│   │   └── Hooks.java               # Setup/teardown hooks
│   │
│   ├── runners/
│   │   └── TestRunner.java          # Cucumber test runner
│   │
│   ├── utils/
│   │   ├── ApiClient.java           # REST API client wrapper
│   │   ├── PayloadBuilder.java      # Test payload builder
│   │   ├── ResponseValidator.java   # Response validation helper
│   │   └── TestBase.java            # Test base configuration
│   │
│   └── payload/
│       ├── OrderPayload.java        # Main order POJO
│       ├── Customer.java            # Customer POJO
│       ├── Address.java             # Address POJO
│       ├── Item.java                # Product item POJO
│       ├── Payment.java             # Payment POJO
│       └── Shipping.java            # Shipping POJO
│
└── src/test/resources/
    └── application.properties       # Configuration properties
```

## Setup Instructions

### 1. Prerequisites
- Java 8+ installed
- Maven 3.6+ installed

### 2. Install Dependencies
```bash
cd c:\Labcrop\LabcropTest_Apex\secondTest
mvn clean install
```

### 3. Run Tests
```bash
mvn test
```

## Test Scenarios Implemented

### Scenario 1: GET Request
```gherkin
Scenario: GET Request - Retrieve sample request data
  Given I set the GET endpoint as "https://echo.free.beeceptor.com/sample-request"
  And I add query parameter "author" with value "beeceptor"
  When I send a GET request
  Then the response status code should be 200
  And the response should contain field "path"
  And the response should contain field "ip"
  And the response should contain headers
```

**Validations:**
- ✓ Response status code is 200
- ✓ Response contains "path" field
- ✓ Response contains "ip" field
- ✓ Response contains headers

### Scenario 2: POST Request
```gherkin
Scenario: POST Request - Submit order with complete details
  Given I set the POST endpoint as "http://echo.free.beeceptor.com/sample-request"
  And I add query parameter "author" with value "beeceptor"
  And I prepare the order payload with customer information
  When I send a POST request
  Then the response status code should be 200
  And the response should contain customer name "Jane Smith"
  And the response should contain customer email "janesmith@example.com"
  And the response should contain payment method "credit_card"
  And the response should contain payment amount "111.97"
  And the response should contain product information "Wireless Headphones"
  And the response should contain order status "processing"
```

**Payload Structure:**
```json
{
  "order_id": "12345",
  "customer": {
    "name": "Jane Smith",
    "email": "janesmith@example.com",
    "phone": "1-987-654-3210",
    "address": {
      "street": "456 Oak Street",
      "city": "Metropolis",
      "state": "NY",
      "zipcode": "10001",
      "country": "USA"
    }
  },
  "items": [
    {"product_id": "A101", "name": "Wireless Headphones", "quantity": 1, "price": 79.99},
    {"product_id": "B202", "name": "Smartphone Case", "quantity": 2, "price": 15.99}
  ],
  "payment": {
    "method": "credit_card",
    "transaction_id": "txn_67890",
    "amount": 111.97,
    "currency": "USD"
  },
  "shipping": {
    "method": "standard",
    "cost": 5.99,
    "estimated_delivery": "2024-11-15"
  },
  "order_status": "processing",
  "created_at": "2024-11-07T12:00:00Z"
}
```

## Key Classes Explained

### ApiClient
Handles all API operations:
- `sendGetRequest()` - Send GET requests
- `sendPostRequest()` - Send POST requests
- `addQueryParameter()` - Add query parameters
- `getStatusCode()` - Extract status code
- `getResponsePath()` - Extract specific JSON path

### ApiSteps
Implements all Gherkin step definitions:
- `@Given` steps for setup
- `@When` steps for API calls
- `@Then` steps for assertions

### PayloadBuilder
Creates sample test payloads:
- `buildSampleOrder()` - Builds complete order object

### ResponseValidator
Helper methods for response validation:
- `validateStatusCode()`
- `validateJsonField()`
- `validateJsonFieldExists()`
- `validateContentType()`
- `validateHeaderValue()`

## Running Tests via Command Line

```bash
# Run all tests
mvn test

# Run with specific runner
mvn test -Dtest=TestRunner

# Clean and run tests
mvn clean test

# Run and generate reports
mvn clean test -DskipTests=false

# Run with verbose output
mvn test -X
```

## Test Reports

After running tests, reports are generated:
- **HTML Report**: `target/cucumber-report.html` - Open in browser
- **JSON Report**: `target/cucumber-report.json` - Machine-readable
- **XML Report**: `target/cucumber-report.xml` - CI/CD integration

## Dependencies Included

- **Cucumber 7.14.0** - BDD framework
- **REST Assured 5.3.2** - REST API testing
- **JUnit 4.13.2** - Testing framework
- **Jackson 2.15.2** - JSON processing
- **Selenium 4.10.0** - Future web automation
- **Hamcrest 2.2** - Assertions library

## Adding New Tests

1. **Add Gherkin Scenario** to `api.feature`:
```gherkin
Scenario: New Test
  Given I set the GET endpoint as "..."
  When I send a GET request
  Then the response status code should be 200
```

2. **Add Step Definition** to `ApiSteps.java`:
```java
@Given("I set the GET endpoint as {string}")
public void i_set_the_get_endpoint(String url) {
    this.endpoint = url;
}
```

3. **Run Tests**:
```bash
mvn test
```

## Troubleshooting

### Issue: Tests not running
**Solution:**
```bash
mvn clean install -U
mvn test
```

### Issue: Cannot find feature files
**Check:**
- Feature files are in `src/test/java/features/`
- TestRunner glue path: `glue = {"stepdefinitions"}`

### Issue: REST Assured not found
**Solution:**
```bash
mvn clean install
```

## Best Practices

✓ Use PayloadBuilder for consistent test data
✓ Keep step definitions simple and focused
✓ Write clear Gherkin language
✓ Reset API client state (handled by Hooks)
✓ Validate multiple assertions per scenario
✓ Use meaningful assertion messages

## Next Steps

1. Run the tests: `mvn test`
2. Check HTML report: `target/cucumber-report.html`
3. Add more test scenarios following the same pattern
4. Integrate with CI/CD pipeline
5. Add authentication if needed
6. Add performance testing scenarios

## Support

For detailed documentation, see `README.md`
For Maven issues, verify Maven is installed: `mvn -v`
For Java issues, verify Java 8+: `java -version`
