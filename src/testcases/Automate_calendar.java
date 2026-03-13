package testcases;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Automate_calendar {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		
		driver.get("https://flights.qedgetech.com");
		//driver.findElement(By.linkText("Register")).click();
		//One way selceting calendar using send keys
		//driver.findElement(By.id("popupDatepicker")).sendKeys("02-12-1993");
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("popupDatepicker")).click();
		String dob = "10-Jan-1990";
		String[] temp= dob.split("-");
		
		String dt = temp[0];
		String month = temp[1];
		String year = temp[2];
		
		Select ylist = new Select(driver.findElement(By.className("ui-datepicker-year")));
				ylist.selectByVisibleText(year);
				
			Select mlist = new	Select(driver.findElement(By.className("ui-datepicker-month")));
			mlist.selectByVisibleText(month);
			
			 WebElement cal = driver.findElement(By.className("ui-datepicker-calendar"));
			List<WebElement> rows = cal.findElements(By.tagName("tr"));
			
			for(int i=1; i<rows.size();i++) {
			List<WebElement> cols =	rows.get(i).findElements(By.tagName("td"));
			for(WebElement element : cols) {
				if (element.getText().equals(dt)) {
					element.click();
					break;
				}
			}
			}
		
	}

	

}
