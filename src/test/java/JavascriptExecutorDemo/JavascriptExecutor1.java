package JavascriptExecutorDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutor1 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize(); 
		WebElement Name = driver.findElement(By.xpath("//input[@id='name']"));
		
		//passing the text into Name box - alternate of sendkeys()
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','vignesh')",Name);
		
		WebElement button = driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click();", button);

		//js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		

	}

}
