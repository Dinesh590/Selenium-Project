package testcases;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_multiple_borwser_windows {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		
		driver.get("https://gmail.com");
// script to capture browser window id using: getwindowhandle();
		
		 /*String cur_windowid = driver.getWindowHandle();
		 System.out.println(cur_windowid);*/
		
		// script to capture browser window id using: getwindowhandles();
		
		/*driver.findElement(By.linkText("Help")).click();
		Set<String> allwindows = driver.getWindowHandles();
		System.out.println(allwindows);*/
		
		//script to separte window ids& run the multiple browser windows
		driver.findElement(By.linkText("Help")).click();
		
		Set<String> allwindows = driver.getWindowHandles();
		
		Object[] windows = allwindows.toArray();
		String window1 = windows[0].toString();
		String window2 = windows[1].toString();
		
		driver.switchTo().window(window2);
		
		driver.findElement(By.linkText("Community")).click();
		
		driver.switchTo().window(window1);
		driver.findElement(By.name("identifier")).sendKeys("Dinesh");
		
	}

}
