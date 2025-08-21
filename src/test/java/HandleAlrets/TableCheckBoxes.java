package HandleAlrets;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableCheckBoxes {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//tbody/tr[1]/td[4]/input[1]")).click();
		
		//driver.findElement(By.xpath("//input[@id='table-container']//input[@type='checkbox']")).click();
		
		List<WebElement> TableCheckBoxes = driver.findElements(By.xpath("//input[@id='productTable']//thead//tbody//tr//th//td//input[@type='checkbox']"));
		
		for(int i = 0;i < TableCheckBoxes.size();i++) {
			TableCheckBoxes.get(i).click();
        	}
        for(WebElement checkbox : TableCheckBoxes) {
        	checkbox.click();
        }

	}

}
