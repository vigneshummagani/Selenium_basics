package WebTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTables {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//number of rows in a table
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		//int rows = driver.findElements(By.tagName("tr")).size();
		
		//System.out.println("no. of Rows-" +rows);
		
		//int colums = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//System.out.println("no. of columns-" +colums);

		//read data from specific row & column
		//String BookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr[4]//td[3]")).getText();
		//System.out.println(BookName);
		
		/*/4)read data from all the rows and colums
		for(int r=2;r<=rows;r++)
		{
			for(int c = 1;c<=colums;c++) {
			String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			System.out.print(value+"\t");
		}
			System.out.println();
		}
		
		//read the data from specific column(or)Table
		for(int r = 2;r<=rows;r++) 
		{
			String authorName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			if(authorName.equals("Mukesh"))
			{
				String BookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(BookName+"\t"+authorName);
			}
			
		}*/
		
		//find total price of books
		int total = 0;
		for(int r = 2;r<=rows;r++)
		{
			String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total=total+Integer.parseInt(price);
		}
		System.out.println("Total Price of the books:"+total);
	}

}
