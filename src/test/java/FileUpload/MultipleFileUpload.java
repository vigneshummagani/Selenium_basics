 package FileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver  = new ChromeDriver();
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		String file1 = "C:\\Users\\Edify\\Pictures\\Screenshots\\Screenshot (2).png";
		String file2 = "C:\\Users\\Edify\\Documents\\Maths.pptx";
		String file3 = "C:\\Users\\Edify\\Documents\\Hall_ticket.pdf";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2+"\n"+file3);
		int NoOfFiles = driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		
		//number of files
		if(NoOfFiles == 3)
		{
			System.out.println("All files uploaded");
		}
		else
		{
			System.out.println("Files are not uploaded");
		}
		
		//validate file names
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Screenshot (2).png")
				&& driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Maths.pptx")
				&& driver.findElement(By.xpath("//ul[@id='fileList']//li[3]")).getText().equals("Hall_ticket.pdf"))
				{
			System.out.println("Files name is matching");
				}
		else
		{
			System.out.println("File name is not matching");
		}

	}

}
