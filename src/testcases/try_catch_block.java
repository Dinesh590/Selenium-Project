package testcases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class try_catch_block {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		// script to run page element  is displayed or not
		driver.get("https://www.google.com");
		
		//positive scenario
		//String link_tobe_check = "Gmail";
		
		// negative scenario
		String link_tobe_check = "Din";
		
		try
		{
			if(driver.findElement(By.linkText(link_tobe_check)).isDisplayed()) {
				System.out.println("test pass");
			}
		}catch(Exception e)
		{
			System.out.println("test fail");
			System.out.println(e.getMessage());
		}
	}

}

