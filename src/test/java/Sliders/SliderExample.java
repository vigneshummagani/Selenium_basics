package Sliders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderExample {
    public static void main(String[] args) {
        // Set path to chromedriver
        //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        // Navigate to the slider demo page
        driver.get("https://jqueryui.com/slider/");

        // Switch to the iframe containing the slider
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

        // Locate the slider handle
        WebElement slider = driver.findElement(By.xpath("//div[@id='slider']/span"));

        // Use Actions to drag the slider
        Actions move = new Actions(driver);
        move.clickAndHold(slider).moveByOffset(100, 0).release().perform();

        // Wait to observe the result
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close the browser
        driver.quit();
    }
}
