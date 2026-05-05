package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import payload.OrderPayload;
import utils.ApiClient;
import utils.PayloadBuilder;

import static org.junit.Assert.*;

public class ApiSteps {
    private String endpoint;
    private OrderPayload orderPayload;
    private Response response;

    @Given("I set the GET endpoint as {string}")
    public void i_set_the_get_endpoint(String url) {
        this.endpoint = url;
    }

    @Given("I set the POST endpoint as {string}")
    public void i_set_the_post_endpoint(String url) {
        this.endpoint = url;
    }

    @Given("I add query parameter {string} with value {string}")
    public void i_add_query_parameter(String key, String value) {
        ApiClient.addQueryParameter(key, value);
    }

    @Given("I prepare the order payload with customer information")
    public void i_prepare_the_order_payload() {
        orderPayload = PayloadBuilder.buildSampleOrder();
        assertNotNull("Order payload should not be null", orderPayload);
    }

    @When("I send a GET request")
    public void i_send_a_get_request() {
        response = ApiClient.sendGetRequest(endpoint);
        assertNotNull("Response should not be null", response);
    }

    @When("I send a POST request")
    public void i_send_a_post_request() {
        response = ApiClient.sendPostRequest(endpoint, orderPayload);
        assertNotNull("Response should not be null", response);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(int statusCode) {
        assertEquals("Status code mismatch", statusCode, response.getStatusCode());
    }

    @Then("the response should contain field {string}")
    public void the_response_should_contain_field(String fieldName) {
        String responseBody = response.getBody().asString();
        assertTrue("Response should contain field: " + fieldName, responseBody.contains(fieldName));
    }

    @Then("the response should contain headers")
    public void the_response_should_contain_headers() {
        assertNotNull("Response headers should not be null", response.getHeaders());
        assertTrue("Response should contain headers", response.getHeaders().size() > 0);
    }

    @Then("the response should contain customer name {string}")
    public void the_response_should_contain_customer_name(String customerName) {
        String responseBody = response.getBody().asString();
        assertTrue("Response should contain customer name: " + customerName, 
                   responseBody.contains(customerName));
    }

    @Then("the response should contain customer email {string}")
    public void the_response_should_contain_customer_email(String email) {
        String responseBody = response.getBody().asString();
        assertTrue("Response should contain email: " + email, responseBody.contains(email));
    }

    @Then("the response should contain payment method {string}")
    public void the_response_should_contain_payment_method(String method) {
        String responseBody = response.getBody().asString();
        assertTrue("Response should contain payment method: " + method, responseBody.contains(method));
    }

    @Then("the response should contain payment amount {string}")
    public void the_response_should_contain_payment_amount(String amount) {
        String responseBody = response.getBody().asString();
        assertTrue("Response should contain amount: " + amount, responseBody.contains(amount));
    }

    @Then("the response should contain product information {string}")
    public void the_response_should_contain_product_information(String productName) {
        String responseBody = response.getBody().asString();
        assertTrue("Response should contain product: " + productName, responseBody.contains(productName));
    }

    @Then("the response should contain order status {string}")
    public void the_response_should_contain_order_status(String status) {
        String responseBody = response.getBody().asString();
        assertTrue("Response should contain order status: " + status, responseBody.contains(status));
    }
}
