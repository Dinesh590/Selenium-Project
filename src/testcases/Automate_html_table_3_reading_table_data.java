package testcases;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automate_html_table_3_reading_table_data {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		driver.get("https://www.railyatri.in/time-table");
		WebElement irctctable = driver.findElement(By.xpath("//div[2]/div[4]/div/table"));
		List<WebElement> rows = irctctable.findElements(By.tagName("tr"));
		// script to read all train no's and train names present in irctc trains table
		/*for(int i=1; i<rows.size(); i++) {
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			String trainno = cols.get(0).getText();
			String trainname = cols.get(1).getText();
			System.out.println(trainno+ "  " + trainname);
			}*/
		
		// script to read all rows of data present in irctc trains table
		
		for(int i=1; i<rows.size(); i++) {
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
		for (WebElement element : cols) {
			String data = element.getText();
			System.out.println(data);
			
		}

	}

}
}
