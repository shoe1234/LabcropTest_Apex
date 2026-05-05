Feature: REST API Testing with Beeceptor - Complete Automation Suite
  Description: Comprehensive REST API testing using Beeceptor mock endpoints
  Framework: Cucumber BDD with REST Assured
  Version: 1.0

  @GetRequest @ApiValidation @Smoke
  Scenario: GET Request - Retrieve sample request data and validate response fields
    Description: Test GET endpoint to retrieve sample request with path, ip, and header validation
    Endpoint: https://echo.free.beeceptor.com/sample-request?author=beeceptor
    Expected: HTTP 200 with path, ip fields and headers
    
    Given I set the GET endpoint as "https://echo.free.beeceptor.com/sample-request"
    And I add query parameter "author" with value "beeceptor"
    When I send a GET request
    Then the response status code should be 200
    And the response should contain field "path"
    And the response should contain field "ip"
    And the response should contain headers

  @PostRequest @ApiValidation @OrderManagement @Smoke
  Scenario: POST Request - Submit order with complete details and validate response
    Description: Test POST endpoint to submit complete order with customer, items, payment and shipping details
    Endpoint: http://echo.free.beeceptor.com/sample-request?author=beeceptor
    Payload: Complex nested order object with customer information, multiple items, payment and shipping
    Expected: HTTP 200 with all order details echoed back in response
    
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
