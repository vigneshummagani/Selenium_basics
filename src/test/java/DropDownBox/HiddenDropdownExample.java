package DropDownBox;

		
		import org.openqa.selenium.*;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class HiddenDropdownExample {
		    public static void main(String[] args) throws InterruptedException {
		    	
		        WebDriver driver = new ChromeDriver();
		        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		        driver.manage().window().maximize();
		        
		        Thread.sleep(3000);
		       // driver.findElement(By.linkText("//ul//li[@class='oxd-main-menu-item-wrapper']"))
		        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
                Thread.sleep(3000);
		        driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
		      // driver.findElement(By.xpath("//ul//li[@class='oxd-main-menu-item-wrapper']")).click();
		        
		       
		    }
	}