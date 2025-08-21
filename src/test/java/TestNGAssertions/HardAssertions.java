package TestNGAssertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {

    @Test
    public void hardAssertionTest() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        String actualTitle = driver.getTitle();
        String expectedTitle = "OrangeHRM Login";

        // Hard assertion - if this fails, test stops here
        Assert.assertEquals(actualTitle, expectedTitle, "Title doesn't match!");

        System.out.println("This line won't execute if assertion fails.");
        driver.quit();
    }
}

