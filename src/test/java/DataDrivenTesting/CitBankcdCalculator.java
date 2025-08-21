package DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CitBankcdCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		driver.manage().window().maximize();
		
		String filepath = System.getProperty("user.dir")+"//testdata//CompoundInterest.xlsx";
		
		int rows = ExcelUtils.getRowCount(filepath,"Sheet1");
		
		for(int i = 1;i <= rows;i++)
		{
			//read data from excel
			String InitialDepositAmount = ExcelUtils.getCellData(filepath, "sheet1", i,0);
			String Length = ExcelUtils.getCellData(filepath, "sheet1", i,1);
			String IntrestRate = ExcelUtils.getCellData(filepath, "sheet1", i,2);
			String Compounding = ExcelUtils.getCellData(filepath, "sheet1", i, 3);
			String Total = ExcelUtils.getCellData(filepath, "sheet1", i,4);
			//String exp_value = ExcelUtils.getCellData(filepath, "sheet1", i,5);
			
			//pass above data into application
			WebElement a = driver.findElement(By.xpath("//input[@id='mat-input-0']"));
			a.clear();
			a.sendKeys(InitialDepositAmount);
			WebElement b = driver.findElement(By.xpath("//input[@id='mat-input-1']"));
			b.clear();
			b.sendKeys(Length);
			WebElement c = driver.findElement(By.xpath("//input[@id='mat-input-2']"));
			c.clear();
			c.sendKeys(IntrestRate);
			
			driver.findElement(By.xpath(""));
			
		    //to be filled.......assignment...

			//Select Cmpdg = new Select(driver.findElement(By.xpath("//div[@id='mat-select-value-1']")));
			//Cmpdg.selectByVisibleText(Compounding);
			
			
			//Select frequencydrp = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			//frequencydrp.selectByVisibleText(frequency);
			
			driver.findElement(By.xpath("//button[@id='CIT-chart-submit']")).click(); // clicked on calculate button
			
			String act_mvalue = driver.findElement(By.xpath("//span[@id='displayTotalValue']")).getText();
			
			//validation
			if(Double.parseDouble(Total)==Double.parseDouble(act_mvalue))
			{
				System.out.println("test passed");
				ExcelUtils.setCellData(filepath, "sheet1", i, 6,"passed");
				ExcelUtils.fillGreenColor(filepath, "sheet1", i, 6);
			}
			else
			{
				System.out.println("test failed");
				ExcelUtils.setCellData(filepath, "sheet1", i, 6,"failed");
				ExcelUtils.fillRedColor(filepath, "sheet1", i, 6);
			}
			Thread.sleep(3000);
			//driver.findElement(By.xpath("//img[@class='PL5']")).click();//clicked on clear button
		}
			

	}

}
