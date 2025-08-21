package DropDownBox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootstrapDropDown {

	public static void main(String[] args) {

      WebDriver driver = new ChromeDriver();
      
      driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
      driver.manage().window().maximize();
      
      driver.findElement(By.xpath("//b[@class='caret']")).click();
      
      //2)Select single option
      //driver.findElement(By.xpath("//input[@value='MySQL']")).click();
      
      //2)capture all the options and find out the size
    
      //ul[@class='multiselect-container dropdown-menu']
      List<WebElement> options = driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));
      System.out.println("Number of options:"+options.size());
      
      /*3)Printing options from dropdown
       enhanced for loop
      for(WebElement op : options) {
    	  System.out.println(op.getText());
      }
      
      //printing the options
      for(int i = 0;i<options.size();i++) {
    	  System.out.println(options.get(i).getText());
      }*/
      
      for(WebElement op:options) {
			String option = op.getText();
			if(op.getText().equals("Java") || op.getText().equals("Python") || op.getText().equals("MySQL")) {
				op.click();
			}
		}
	}

}