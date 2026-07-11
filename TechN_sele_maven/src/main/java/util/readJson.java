package util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class readJson {

    private static final Logger logger = LoggerFactory.getLogger(readJson.class);

    /**
     * Reads a JSON file and parses it into a JSONObject
     * 
     * @param filePath Path to the JSON file (relative to project root)
     * @return JSONObject or null if error occurs
     */
    public static JSONObject readJsonFile(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            logger.error("Invalid file path provided");
            return null;
        }

        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            JSONObject jsonObject = new JSONObject(content);
            logger.info("Successfully read JSON file: {}", filePath);
            return jsonObject;
        } catch (IOException e) {
            logger.error("Error reading JSON file: {}", filePath, e);
        } catch (JSONException e) {
            logger.error("Error parsing JSON from file: {}", filePath, e);
        }
        return null;
    }

    /**
     * Retrieves a JSON object for a specific test case key
     * 
     * @param filePath Path to the JSON file
     * @param testCaseKey Key name (e.g., "TC1", "TC2")
     * @return JSONObject for that test case or null if not found
     */
    public static JSONObject getTestCaseData(String filePath, String testCaseKey) {
        if (testCaseKey == null || testCaseKey.isEmpty()) {
            logger.error("Invalid test case key provided");
            return null;
        }

        try {
            JSONObject root = readJsonFile(filePath);
            if (root == null) {
                return null;
            }

            if (!root.has(testCaseKey)) {
                logger.error("Test case key '{}' not found in JSON", testCaseKey);
                return null;
            }

            JSONObject testData = root.getJSONObject(testCaseKey);
            logger.info("Retrieved test data for key: {}", testCaseKey);
            return testData;

        } catch (JSONException e) {
            logger.error("Error retrieving test case '{}' from JSON", testCaseKey, e);
        }
        return null;
    }

    /**
     * Gets a specific value from a test case
     * 
     * @param filePath Path to the JSON file
     * @param testCaseKey Test case key
     * @param valueKey The specific field to retrieve
     * @return Value as String or null if not found
     */
    public static String getValue(String filePath, String testCaseKey, String valueKey) {
        if (valueKey == null || valueKey.isEmpty()) {
            logger.error("Invalid value key provided");
            return null;
        }

        try {
            JSONObject testData = getTestCaseData(filePath, testCaseKey);
            if (testData == null) {
                return null;
            }

            if (!testData.has(valueKey)) {
                logger.error("Key '{}' not found in test case '{}'", valueKey, testCaseKey);
                return null;
            }

            Object value = testData.get(valueKey);
            logger.info("Retrieved value for {}.{}: {}", testCaseKey, valueKey, value);
            return value.toString();

        } catch (JSONException e) {
            logger.error("Error retrieving value {}.{}", testCaseKey, valueKey, e);
        }
        return null;
    }

    /**
     * Gets an array from a test case
     * 
     * @param filePath Path to the JSON file
     * @param testCaseKey Test case key
     * @param arrayKey The array field to retrieve
     * @return JSONArray or null if not found
     */
    public static JSONArray getArray(String filePath, String testCaseKey, String arrayKey) {
        if (arrayKey == null || arrayKey.isEmpty()) {
            logger.error("Invalid array key provided");
            return null;
        }

        try {
            JSONObject testData = getTestCaseData(filePath, testCaseKey);
            if (testData == null) {
                return null;
            }

            if (!testData.has(arrayKey)) {
                logger.error("Array key '{}' not found", arrayKey);
                return null;
            }

            JSONArray array = testData.getJSONArray(arrayKey);
            logger.info("Retrieved array '{}' with {} items", arrayKey, array.length());
            return array;

        } catch (JSONException e) {
            logger.error("Error retrieving array {}.{}", testCaseKey, arrayKey, e);
        }
        return null;
    }
}
