package ChromeOptions;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsAtRunTime {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		
		File file = new File("C:\\Users\\Edify\\Automation FIles\\SelectorsHu.crx");
		File file1 = new File("C:\\Users\\Edify\\Automation FIles\\uBlock.crx");
		
		options.addExtensions(file);
		options.addExtensions(file1);
		WebDriver driver = new ChromeDriver(options);
		
		driver.get("https://text-compare.com/");

	}

}
