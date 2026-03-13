package testcases;

import java.nio.channels.SelectableChannel;
import java.nio.channels.Selector;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Automate_select_dropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		driver.get("https://www.facebook.com");
		driver.findElement(By.linkText("Create new account")).click();
		Select dlist = new Select(driver.findElement(By.id("day")));
		dlist.selectByIndex(2);
		//Thread.sleep(2000);
		//dlist.selectByVisibleText("20");
		
		 Select mlist = new Select(driver.findElement(By.name("birthday_month")));
		 mlist.selectByValue("5");
		 
		 Select ylist = new Select(driver.findElement(By.name("birthday_year")));
		 ylist.selectByVisibleText("1993");
		
	}

	
}
