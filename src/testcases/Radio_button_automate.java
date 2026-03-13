package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_button_automate {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		driver.get("https://facebook.com");
		driver.findElement(By.linkText("Create new account")).click();
		//click radio button
		driver.findElement(By.xpath("//input[@name='sex'and @value='2']")).click();
		//count no of radio buttons in page
		List<WebElement> radios = driver.findElements(By.xpath(("//input[@type='radio']")));
		System.out.println(radios.size());

	}

}
