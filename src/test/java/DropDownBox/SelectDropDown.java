package DropDownBox; 

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class SelectDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		
		WebElement  countrydropdown = driver.findElement(By.xpath("//select[@id='country']"));
		Select dropdown = new Select(countrydropdown);
		
		//dropdown.selectByVisibleText("Japan");
		//dropdown.selectByValue("China");
		//dropdown.selectByIndex(5);
		
		List<WebElement> options = dropdown.getOptions();
		System.out.println("Number of options in drop down:" +options.size());
		
		/*/print in position
		for(int i = 0;i < options.size();i++) {
			System.out.println(options.get(i).getText());
		}
		
		//enhanced for loop
		for(WebElement op : options) {
			System.out.println(op.getText());
		}*/
		
		//selecting multiple options
		
	}
}
