package testcases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_alerts_allpopups {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		
		driver.get("https://flights.qedgetech.com");
		
		driver.findElement(By.name("email")).sendKeys("chapaladinesh@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Dinesh@359");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.linkText("Flight Bookings")).click();
		driver.findElement(By.linkText("Delete")).click();
		
	   String alertmsg=	driver.switchTo().alert().getText();
	  // System.out.println(alertmsg);
	   
	   if (alertmsg.toLowerCase().contains("delete")) {
		   driver.switchTo().alert().accept();
	}else {
		driver.switchTo().alert().dismiss();
	}

	}

}
