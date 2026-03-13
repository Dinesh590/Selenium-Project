package testcases;

import java.awt.Checkbox;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Check_box_elements {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		driver.get("https://flights.qedgetech.com");

		driver.findElement(By.linkText("Register")).click();
		/*
		 * //Check box select driver.findElement(By.id("flexCheckChecked")).click();
		 * Thread.sleep(2000); // Check box unselect
		 * driver.findElement(By.id("flexCheckChecked")).click();
		 */
		// script to select checkbox based on its selected status
		WebElement chkbox = driver.findElement(By.id("flexCheckChecked"));
		if (!chkbox.isSelected()) {
			chkbox.click();

		}
	}

}
