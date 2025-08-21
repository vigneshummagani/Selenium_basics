package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DDExample {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.get("https://demo.guru99.com/test/drag_drop.html");
		 driver.manage().window().maximize();
		 
		 //1) Bank//debit side
		 WebElement Bank = driver.findElement(By.xpath("//a[normalize-space()='BANK']")); 
		 WebElement Account1 = driver.findElement(By.xpath("//ol[@id='bank']//li[@class='placeholder']"));
		 
		 Actions Act = new Actions(driver);
		 Thread.sleep(5000);
		 
		 
		 Act.dragAndDrop(Bank, Account1).build().perform();
		
		//2)Sales // Credit side
		 WebElement money = driver.findElement(By.xpath("//section[@id='g-container-main']//li[4]//a[1]")); 
		 WebElement Amount = driver.findElement(By.xpath("//ol[@id='amt7']//li[@class='placeholder']"));
		 
		 Thread.sleep(5000);
		 Act.dragAndDrop(money, Amount).build().perform();
		 
	}

}
