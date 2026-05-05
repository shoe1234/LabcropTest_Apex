package utils;

import io.restassured.RestAssured;

public class TestBase {
    
    public static void setUpAPIContext() {
        // Set default REST Assured configuration
        RestAssured.baseURI = "";
        RestAssured.port = -1;
        RestAssured.basePath = "";
    }

    public static void printTestInfo(String testName) {
        System.out.println("\n========== " + testName + " ==========");
    }

    public static void printRequestInfo(String endpoint, String method) {
        System.out.println("Request Method: " + method);
        System.out.println("Request Endpoint: " + endpoint);
    }

    public static void printResponseInfo(int statusCode, String responseBody) {
        System.out.println("Response Status Code: " + statusCode);
        System.out.println("Response Body: " + responseBody);
    }
}
