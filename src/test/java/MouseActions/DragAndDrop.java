package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		 driver.manage().window().maximize();
		 
		 WebElement Seoul = driver.findElement(By.xpath("//div[@id='box5']"));
		 
		 WebElement SouthKorea = driver.findElement(By.xpath("//div[@id='box105']"));
		 
		 Actions Act = new Actions(driver);
		 Thread.sleep(5000);
		 
		 System.out.println(Act);
		 
		Act.dragAndDrop(Seoul, SouthKorea).build().perform();
		 
		 

	}

}
