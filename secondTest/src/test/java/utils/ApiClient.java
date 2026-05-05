package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    private static RequestSpecification requestSpec;
    private static Response response;

    public ApiClient() {
        requestSpec = RestAssured.given();
    }

    public static void setBaseUri(String uri) {
        requestSpec = RestAssured.given().baseUri(uri);
    }

    public static void addQueryParameter(String key, String value) {
        requestSpec.queryParam(key, value);
    }

    public static void addHeader(String key, String value) {
        requestSpec.header(key, value);
    }

    public static void setContentType(String contentType) {
        requestSpec.contentType(contentType);
    }

    public static Response sendGetRequest(String endpoint) {
        response = requestSpec.get(endpoint);
        return response;
    }

    public static Response sendPostRequest(String endpoint, Object payload) {
        response = requestSpec
                .contentType("application/json")
                .body(payload)
                .post(endpoint);
        return response;
    }

    public static Response sendPutRequest(String endpoint, Object payload) {
        response = requestSpec
                .contentType("application/json")
                .body(payload)
                .put(endpoint);
        return response;
    }

    public static Response sendDeleteRequest(String endpoint) {
        response = requestSpec.delete(endpoint);
        return response;
    }

    public static int getStatusCode() {
        return response.getStatusCode();
    }

    public static String getResponseBody() {
        return response.getBody().asString();
    }

    public static Object getResponsePath(String path) {
        return response.jsonPath().get(path);
    }

    public static boolean isFieldPresent(String fieldPath) {
        try {
            Object value = response.jsonPath().get(fieldPath);
            return value != null;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isHeaderPresent(String headerName) {
        return response.getHeader(headerName) != null;
    }

    public static String getHeaderValue(String headerName) {
        return response.getHeader(headerName);
    }

    public static Response getLastResponse() {
        return response;
    }

    public static void resetRequestSpec() {
        requestSpec = RestAssured.given();
    }
}
