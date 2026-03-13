package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automate_calendar2 {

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
		
		driver.findElement(By.id("search-date")).click();
		
		//String flydate = "22-May-2026";
		String flydate = "22 May 2026";
		//String[] temp = flydate.split("-");
		String[] temp = flydate.split(" ");
		String dt = temp[0];
		String month = temp[1];
		String year = temp[2];
		
		String calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		
		while (!calyear.equals(year)) {
			driver.findElement(By.linkText("Next")).click();
			calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		}
		String calmonth = driver.findElement(By.className("ui-datepicker-month")).getText();
		while (!calmonth.equalsIgnoreCase(month)) {
			driver.findElement(By.linkText("Next")).click();
			calmonth = driver.findElement(By.className("ui-datepicker-month")).getText();
		}
		 WebElement cal = driver.findElement(By.className("ui-datepicker-calendar"));
		List<WebElement> rows = cal.findElements(By.tagName("tr"));
		for (int i = 1; i <rows.size(); i++) {
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			for (WebElement element : cols) {
				if (element.getText().equals(dt)) {
					element.click();
					break;
				}
				
			}
			
		}
		

	}

}
