package HandlingBrokenLinks;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		//capture all the links from website
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links:"+links.size());
		
		int noOfBrokenLinks  = 0;
		int noOfunBrokenLinks  = 0;
		
		for(WebElement linkElement:links)
		{
			String hrefatValue = linkElement.getAttribute("href");
			
			if(hrefatValue == null || hrefatValue.isEmpty()){
				System.out.println("href attribute value is null or empty.So Not Possible to check");
				continue;
			}
				//hit url to the server
			try {
			URL linkurl = new URL(hrefatValue);//converted href value from string to URL format
			HttpURLConnection conn = (HttpURLConnection) linkurl.openConnection();//open connection to the server
			conn.connect();
			
			if(conn.getResponseCode()>=400)
			{
				System.out.println(hrefatValue+"====>Broken link");
				noOfBrokenLinks++;
			}
			else
			{
				System.out.println(hrefatValue+"====>Not a broken link");
				noOfunBrokenLinks++;			
				}
		}
		catch(Exception e)
		{
			
		} 

	}
		System.out.println("Number of broken links:"+noOfBrokenLinks);
		System.out.println("Number of unbroken links:"+noOfunBrokenLinks);

}
}
