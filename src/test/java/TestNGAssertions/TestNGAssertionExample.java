package TestNGAssertions;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestNGAssertionExample {

    @Test
    public void verifyGoogleTitle() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        String expectedTitle = "Google";
        String actualTitle = driver.getTitle();

        // Assertion to verify title
        Assert.assertEquals(actualTitle, expectedTitle, "Title does not match!");

        driver.quit();
    }
}
