package testcases;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Capturing_screenshot {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		
		driver.get("https://flights.qedgetech.com");
		
		driver.findElement(By.name("email")).sendKeys("chapaladinesh@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Dinesh@359");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		// code to capture screenshot
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File srcfile = ts.getScreenshotAs(OutputType.FILE);
		File trgfile= new File("d:\\defect.bmp");
		
		FileUtils.copyFile(srcfile, trgfile);

	}

}
