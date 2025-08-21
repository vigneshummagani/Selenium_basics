package HandleAlrets;







import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBox {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) select specific checkbox
		//driver.findElement(By.xpath("//div[@class='blog-posts hfeed']//div[4]//div[1]")).click();
		//input[@class='table-container' and @type='table-container']
		//input[@class='form-check-input' and @type='checkbox']
		
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		/*
        for(int i = 0;i < checkboxes.size();i++) {
        	checkboxes.get(i).click();
        	}
        
        for(WebElement checkbox : checkboxes) {
        	checkbox.click();
        }*/
        
        for(int i = 4;i < checkboxes.size();i++) {
        	checkboxes.get(i).click();
        }
	}
	

}
