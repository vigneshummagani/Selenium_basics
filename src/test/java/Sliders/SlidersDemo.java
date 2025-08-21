package Sliders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SlidersDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://www.jqueryscript.net/demo/Highly-Customizable-Range-Slider-Plugin-For-Bootstrap-Bootstrap-Slider/");
        driver.manage().window().maximize();
        
        Actions act = new Actions(driver);
        //min slider
        WebElement min_slider = driver.findElement(By.cssSelector(".slider-handle.min-slider-handle.round[aria-valuemin='10']"));
        System.out.println("default Location of min slider:"+min_slider.getLocation());//(355,688)
		act.dragAndDropBy(min_slider,10,688).perform();
	    System.out.println("Location of min slider after moving:"+min_slider.getLocation());
	    
	   
	   /*/Max Slider
	    WebElement max_slider = driver.findElement(By.cssSelector(".slider-handle.max-slider-handle.round[aria-valuemin='10']"));
        System.out.println("default Location of min slider:"+max_slider.getLocation());//(420,604)
		act.dragAndDropBy(max_slider,10 ,604).perform();
	    System.out.println("Location of min slider after moving:"+max_slider.getLocation());*/
	    
	}

}
