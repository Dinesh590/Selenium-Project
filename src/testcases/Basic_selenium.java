package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Basic_selenium {

	public static void main(String[] args) {
		
		/*System.setProperty("webdriver.gecko.driver", "geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.get("http://facebook.com"); */
		
		
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("http://gmail.com");
		
		/*driver.navigate().to("http://facebook.com");
		driver.navigate().back();
	    driver.navigate().forward();
	    driver.navigate().refresh();*/
		driver.findElement(By.linkText("Privacy")).click();
	    //driver.close();
	    driver.quit();
	}

}
