package DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		
		String filepath = System.getProperty("user.dir")+"//testdata//Caldata.xlsx"; 
		
		int rows = ExcelUtils.getRowCount(filepath,"Sheet1"); 
		
		for(int i = 1;i <= rows;i++)
		{
			//read data from excel
			String principle = ExcelUtils.getCellData(filepath, "sheet1",i ,0);
			String rateofintrest=ExcelUtils.getCellData(filepath, "sheet1", i,1);
			String period = ExcelUtils.getCellData(filepath, "sheet1", i,2);
			String period1 = ExcelUtils.getCellData(filepath, "sheet1", i,3);
			String frequency = ExcelUtils.getCellData(filepath, "sheet1", i,4);
			String exp_mvalue = ExcelUtils.getCellData(filepath, "sheet1", i,5);
			
			//pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(principle);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateofintrest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period);
			
			Select perdrp = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			perdrp.selectByVisibleText(period1);
			
			
			Select frequencydrp = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			frequencydrp.selectByVisibleText(frequency);
			
			driver.findElement(By.xpath("//div[@class='cal_div']//a[1]")).click(); // clicked on calculate button
			
			String act_mvalue = driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
			
			//validation
			if(Double.parseDouble(exp_mvalue)==Double.parseDouble(act_mvalue))
			{
				System.out.println("test passed");
				ExcelUtils.setCellData(filepath, "sheet1", i, 7,"passed");
				ExcelUtils.fillGreenColor(filepath, "sheet1", i, 7);
			}
			else
			{
				System.out.println("test failed");
				ExcelUtils.setCellData(filepath, "sheet1", i, 7,"failed");
				ExcelUtils.fillRedColor(filepath, "sheet1", i, 7);
			}
			Thread.sleep(3000);
			driver.findElement(By.xpath("//img[@class='PL5']")).click();//clicked on clear button
		}
			

		
		}
	}


