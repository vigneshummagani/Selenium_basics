package TestNGAssertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionExample {

    @Test
    public void softAssertionTest() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        String actualTitle = driver.getTitle();

        SoftAssert softAssert = new SoftAssert();//-----

        softAssert.assertEquals(actualTitle, "Wrong Title", "Title check failed");
        softAssert.assertTrue(driver.getCurrentUrl().contains("orangehrmlive"), "URL does not contain 'orangehrmlive'");
        
        System.out.println("Even if assertions fail, this line runs.");

        driver.quit();

        // Mandatory to trigger assertion results
        softAssert.assertAll();
    }
}
