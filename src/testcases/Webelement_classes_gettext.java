package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelement_classes_gettext {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		
		//
		//get text();
		/*driver.get("https://www.facebook.com/");
		String msg = driver.findElement(By.className("_8eso")).getText();
		System.out.println(msg);*/
		
		driver.get("https://www.google.com/");
		List<WebElement> links = driver.findElements(By.tagName("a"));
		// for each loop
		
		for(WebElement element : links){
			String linkname = element.getText();
			System.out.println(linkname);
		}
		

	}

}
