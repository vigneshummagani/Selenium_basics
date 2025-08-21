package SVGElements;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
public class SVGElements {

	public static void main(String[] args) {
		
		        WebDriver driver = new ChromeDriver();
		        driver.get("https://petdiseasealerts.org/forecast-map");

		        // Wait for the iframe and switch to it (SVG is inside iframe)
		        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@src, 'map')]")));

		        // Find all SVG path elements (states in the USA map)
		        List<WebElement> states = driver.findElements(By.xpath("//*[local-name()='svg']//*[local-name()='path']"));
		        System.out.println("Total SVG paths (states) found: " + states.size());

		        // Click or get info from a specific state
		        for (WebElement state : states) {
		            String stateName = state.getAttribute("name");
		            System.out.println("State: " + stateName);
		        }

		        //driver.quit();
		    }
		
	}


