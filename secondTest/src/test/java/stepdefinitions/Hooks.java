package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import utils.ApiClient;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("========== Starting API Test ==========");
        ApiClient.resetRequestSpec();
    }

    @After
    public void tearDown() {
        System.out.println("========== Test Completed ==========");
    }
}
