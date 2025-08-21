package FileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleFileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stubWebDriver driver  = new ChromeDriver();
		WebDriver driver  = new ChromeDriver();
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		WebElement uploadElement = driver.findElement(By.xpath("//input[@id='filesToUpload']"));

        // Provide the file path to the input element
        uploadElement.sendKeys("C:\\Users\\Edify\\Documents\\Maths.pptx");
        uploadElement.sendKeys("C:\\Users\\Edify\\Pictures\\Screenshots\\Screenshot (2).png");
       
        // Submit the form or click upload button
       // driver.findElement(By.id("submit")).click();


	}

}
