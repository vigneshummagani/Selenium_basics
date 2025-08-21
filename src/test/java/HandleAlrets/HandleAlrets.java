package HandleAlrets;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlrets {
	public static void main(String[]args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		 driver.manage().window().maximize();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 //Alert myalert = driver.switchTo.alert();
		 
		//1) normal alert with ok button
		 driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		 
		 
		 Alert myalert = driver.switchTo().alert();
		 System.out.println(myalert.getText());
		 myalert.accept();
		 Thread.sleep(5000);
		 //2) confirmation Alert - ok & cancel
		 driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		 
		// driver.switchTo().alert().accept();
		 driver.switchTo().alert().dismiss();
		 /*
		 System.out.println(confirmationAlert.getText());
		 confirmationAlert.dismiss();
		 //confirmationAlert.accept();*/
		 
		 Thread.sleep(3000);
         driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		 
		 Alert PromptAlert = driver.switchTo().alert();
		 System.out.println(PromptAlert.getText());
		 PromptAlert.sendKeys("vignesh");
		 PromptAlert.accept();
		 
		 
	}

}
