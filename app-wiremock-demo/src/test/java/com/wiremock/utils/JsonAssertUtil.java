package com.wiremock.utils;

import org.json.JSONObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Utility class for JSON assertions and comparison.
 * This class provides methods to compare JSON strings based on content rather than exact string matching.
 * It allows for flexible assertions that aren't affected by whitespace or field ordering.
 * 
 * @author App Security Team
 * @version 1.0
 * @since 2025-08-09
 */
public class JsonAssertUtil {
    
    /**
     * Compares two JSON strings by parsing them into JSONObjects
     * and checking if they have the same fields and values regardless of field order or formatting.
     * This method provides a more flexible comparison than simple string equality.
     * 
     * The comparison checks that:
     * 1. All keys in the expected JSON exist in the actual JSON
     * 2. All values in the expected JSON match the corresponding values in the actual JSON
     * 3. No unexpected keys exist in the actual JSON that aren't in the expected JSON
     * 4. Both strings are considered equal if they're both empty
     * 
     * @param expected The expected JSON string that represents the desired response
     * @param actual The actual JSON string returned from the system under test
     * @throws org.json.JSONException if either string is not valid JSON
     * @throws AssertionError if the JSONs don't match in content
     */
    public static void assertJsonEquals(String expected, String actual) {
        if (expected.isEmpty() && actual.isEmpty()) {
            return; // Both empty strings, they are equal
        }
        JSONObject expectedJson = new JSONObject(expected);
        JSONObject actualJson = new JSONObject(actual);
        
        // Check if all expected keys are in the actual JSON
        for (String key : expectedJson.keySet()) {
            assertTrue(actualJson.has(key), "JSON missing key: " + key);
            assertEquals(expectedJson.get(key).toString(), actualJson.get(key).toString(), 
                       "Value mismatch for key: " + key);
        }
        
        // Check if all actual keys are in the expected JSON (ensures no extra keys)
        for (String key : actualJson.keySet()) {
            assertTrue(expectedJson.has(key), "Unexpected key in response: " + key);
        }
    }
}
