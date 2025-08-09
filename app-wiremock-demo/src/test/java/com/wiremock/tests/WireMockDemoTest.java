package com.wiremock.tests;

import com.wiremock.utils.ApiClient;
import com.wiremock.utils.JsonAssertUtil;
import com.wiremock.utils.WireMockServerManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test class for WireMock demonstration.
 * This class tests various HTTP response codes for the user endpoint.
 * Uses WireMockServerManager to start a mock server and ApiClient to make requests.
 * The assertions use JsonAssertUtil to compare JSON responses regardless of field order.
 */
public class WireMockDemoTest {
    private WireMockServerManager serverManager;
    private ApiClient apiClient;

    /**
     * Set up method executed before each test.
     * Initializes a WireMockServerManager on port 8085 and starts it.
     * Creates an ApiClient pointing to the mock server.
     * 
     * @throws Exception if server fails to start
     */
    @BeforeEach
    public void setup() throws Exception {
        serverManager = new WireMockServerManager(8085);
        serverManager.start();
        apiClient = new ApiClient("http://localhost:8085");
    }

    /**
     * Tear down method executed after each test.
     * Stops the WireMockServerManager to clean up resources.
     */
    @AfterEach
    public void teardown() {
        serverManager.stop();
    }

    /**
     * Tests the user endpoint with a 200 OK response.
     * Verifies that the response body contains the expected JSON fields and values.
     * This tests a successful user fetch operation returning user details.
     * 
     * @throws Exception if the API call fails
     */
    @Test
    public void testUserEndpoint200() throws Exception {
        String responseBody = apiClient.getEndpoint("/api/user/123?status=200");
        String expectedJson = """
            {
                "id": "123",
                "name": "Test User",
                "role": "Developer",
                "message": "Welcome back to the system!"
            }
            """;
        JsonAssertUtil.assertJsonEquals(expectedJson, responseBody);
    }

    /**
     * Tests the user endpoint with a 201 Created response.
     * Verifies that the response body contains the expected JSON fields and values.
     * This tests a successful user creation operation.
     * 
     * @throws Exception if the API call fails
     */
    @Test
    public void testUserEndpoint201() throws Exception {
        String responseBody = apiClient.getEndpoint("/api/user/123?status=201");
        String expectedJson = """
            {
                "id": "123",
                "status": "created",
                "message": "User successfully created on 2025-08-09"
            }
            """;
        JsonAssertUtil.assertJsonEquals(expectedJson, responseBody);
    }

    /**
     * Tests the user endpoint with a 202 Accepted response.
     * Verifies that the response body contains the expected JSON fields and values.
     * This tests a successful request acceptance that will be processed asynchronously.
     * 
     * @throws Exception if the API call fails
     */
    @Test
    public void testUserEndpoint202() throws Exception {
        String responseBody = apiClient.getEndpoint("/api/user/123?status=202");
        String expectedJson = """
            {
                "id": "123",
                "status": "pending",
                "message": "Update request accepted, processing in progress."
            }
            """;
        JsonAssertUtil.assertJsonEquals(expectedJson, responseBody);
    }

    /**
     * Tests the user endpoint with a 204 No Content response.
     * Verifies that the response body is empty as expected for this status code.
     * This tests a successful operation that doesn't return any content.
     * 
     * @throws Exception if the API call fails
     */
    @Test
    public void testUserEndpoint204() throws Exception {
        String responseBody = apiClient.getEndpoint("/api/user/123?status=204");
        assertEquals("", responseBody);
    }
}