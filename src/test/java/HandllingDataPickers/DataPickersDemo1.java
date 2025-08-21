package HandllingDataPickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataPickersDemo1 {
	static void SelectFutureDate(WebDriver driver,String month,String year,String date)
	{
	while(true) {
		String CurrentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		String CurrentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		if(CurrentMonth.equals(month) && CurrentYear.equals(year)) 
		{
			break;
		}
		driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		
	}
	List <WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
	for(WebElement dt:allDates) 
	{
		if(dt.getText().equals(date))
		{
			dt.click();
			break;
		}
	}	
	
}
	
	static void SelectPastDate(WebDriver driver,String month,String year,String date)
	{
	while(true)
        {
		String CurrentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		String CurrentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		if(CurrentMonth.equals(month) && CurrentYear.equals(year)) 
		{
			break;
		}
		
		driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
	    }
	
	
	
		List <WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
		for(WebElement dt:allDates) 
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//Switch  to frame
		driver.switchTo().frame(0);
		
		//Method1:Using SendKeys
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("05/16/2025");
		
		//Method2:using date picker
		//expected data
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		String year = "2024";
		String month = "May";
		String date = "16";
		
		//SelectFutureDate(driver,month,year, date);
		SelectPastDate(driver,month,year, date);
		
 
	}

}
