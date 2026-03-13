package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automate_html_table_2 {

	public static void main(String[] args) {
		//script to count no of rows in irctc trains table
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		driver.get("https://www.railyatri.in/time-table");
		WebElement irctctable = driver.findElement(By.xpath("//div[2]/div[4]/div/table"));
		List<WebElement> rows = irctctable.findElements(By.tagName("tr"));
		//html/body/div[1]/div[1]/div[2]/div[4]/div/table
		//System.out.println("count of rows"+rows.size());
		
		//script to count no of columns in irctc trains table
		List<WebElement> cols = rows.get(1).findElements(By.tagName("td"));
		System.out.println("count of columns"+cols.size());

	}

}
