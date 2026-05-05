package utils;

import io.restassured.response.Response;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ResponseValidator {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static boolean validateStatusCode(Response response, int expectedStatusCode) {
        return response.getStatusCode() == expectedStatusCode;
    }

    public static boolean validateJsonField(Response response, String jsonPath, Object expectedValue) {
        try {
            Object actualValue = response.jsonPath().get(jsonPath);
            return actualValue != null && actualValue.equals(expectedValue);
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean validateJsonFieldExists(Response response, String jsonPath) {
        try {
            Object value = response.jsonPath().get(jsonPath);
            return value != null;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean validateJsonFieldContains(Response response, String jsonPath, String value) {
        try {
            Object fieldValue = response.jsonPath().get(jsonPath);
            return fieldValue != null && fieldValue.toString().contains(value);
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean validateContentType(Response response, String expectedContentType) {
        String contentType = response.getContentType();
        return contentType != null && contentType.contains(expectedContentType);
    }

    public static boolean validateHeaderExists(Response response, String headerName) {
        return response.getHeader(headerName) != null;
    }

    public static boolean validateHeaderValue(Response response, String headerName, String expectedValue) {
        String headerValue = response.getHeader(headerName);
        return headerValue != null && headerValue.equals(expectedValue);
    }

    public static String getJsonPath(Response response, String jsonPath) {
        try {
            Object value = response.jsonPath().get(jsonPath);
            return value != null ? value.toString() : null;
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean isValidJson(String responseBody) {
        try {
            objectMapper.readTree(responseBody);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void printValidationResult(String validationName, boolean result) {
        String status = result ? "✓ PASSED" : "✗ FAILED";
        System.out.println(status + " - " + validationName);
    }
}
