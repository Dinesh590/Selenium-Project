package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automate_html_table {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		driver.get("https://money.rediff.com/tools/forex");
		//count a rows in a table
		List<WebElement> rows = driver.findElement(By.className("dataTable")).findElements(By.tagName("tr"));
		//System.out.println(rows.size());
		
		// count a columns in a table
		//List<WebElement> cols = rows.get(0).findElements(By.tagName("th"));
		//System.out.println(cols.size());
		//count a no of columns table
		List<WebElement> cols = rows.get(1).findElements(By.tagName("td"));
		System.out.println(cols.size());
	}

}
