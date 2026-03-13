package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_auto_suggestions_AJAX {
  // script to read and print auto suggestions for selenium keyword in google
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		
		driver.get("https://www.google.com");
		
		/*driver.findElement(By.className("gLFyf")).sendKeys("selenium");
		
		Thread.sleep(2000);
       List<WebElement> keywordlist = driver.findElement(By.className("G43f7e")).findElements(By.tagName("li"));
       System.out.println(keywordlist.size());
       for(WebElement element : keywordlist) {
    	   System.out.println(element.getText());
       }*/
		// click on selenium download auto suggestions list
		        
		driver.findElement(By.className("gLFyf")).sendKeys("selenium");
		Thread.sleep(2000);
				List<WebElement> keywordlist = driver.findElement(By.className("G43f7e")).findElements(By.tagName("li"));
				for(WebElement element : keywordlist) {
			    	   if(element.getText().contains("selenium downl0ad")) {
			    		   element.click();
			    		   break;
			    	   }
			       }
	}

}
