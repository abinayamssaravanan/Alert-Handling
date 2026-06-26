package utils;

import org.testng.Assert;
import org.openqa.selenium.WebElement;

public class AssertUtil {

    public static void assertElementVisible(WebElement element, String message) {
        Assert.assertTrue(element.isDisplayed(), message);
    }

    public static void assertTextContains(String actual, String expected, String message) {
        Assert.assertTrue(actual.contains(expected),
                message + " | Expected: " + expected + " | Actual: " + actual);
    }

    public static void assertNotEmpty(String value, String message) {
        Assert.assertTrue(value != null && !value.isEmpty(), message);
    }

    public static void failTest(String message) {
        Assert.fail(message);
    }
}