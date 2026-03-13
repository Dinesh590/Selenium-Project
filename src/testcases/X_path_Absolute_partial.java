package testcases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_path_Absolute_partial {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		// contains
		
		driver.get("https://www.snapdeal.com"); 
		//absolute xpath
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[1]/div[2]/div[3]/span")).click();
		//html/body/div[1]/div[4]/div/div[1]/button/svg/line[1]
		//html/body/div[1]/div[4]/div/div[1]/button
		//partial xpath
		Thread.sleep(5000);

		driver.findElement(By.xpath("//div/div[1]/button")).click();
	}

}
