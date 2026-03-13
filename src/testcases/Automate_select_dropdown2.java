package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Automate_select_dropdown2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		driver.get("https://www.amazon.com");
		
		WebElement element;
		element = driver.findElement(By.id("searchDropdownBox"));
		
		Select cat = new Select(element);
		
		/*List<WebElement> catlist = cat.getOptions();
		int itemcont = catlist.size();
		System.out.println(itemcont);*/
		
		
		
		String item_tobe_check = "Demo";
		
		try {
			cat.selectByVisibleText(item_tobe_check);
			System.out.println(item_tobe_check+ "is present in the list, test pass");
		} catch (Exception e) {
			System.out.println(item_tobe_check+"is not present in the list, test failed");
			
			
		}

	}
	

}
