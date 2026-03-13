package testcases;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.w3c.dom.stylesheets.LinkStyle;

public class Automate_links_working_or_not_basedonthe_title {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);

		//driver.get("https://www.facebook.com");
		
		
		//get title of page
		/*driver.findElement(By.linkText("Forgotten password?")).click();
		String pgtitle = driver.getTitle();
		if (pgtitle.contains("Forgotten Password")) {
			System.out.println("test pass");
			
		}else {
			System.out.println("test fail");
		}*/
		
		// get url page on working or not
		
       /*driver.findElement(By.linkText("Sign up")).click(); 
        String pgurl = driver.getCurrentUrl();
        if (pgurl.contains("reg")) {
        	System.out.println("test pass");	
		}else {
			System.out.println("test failed");
		}*/
		
		//to check link working or not based on the presence of element
		/*driver.findElement(By.linkText("Log in")).click();
		 try {
			 if (driver.findElement(By.name("login")).isDisplayed()) {
				 System.out.println("test pass");
			}
		} catch (Exception e) {
			System.out.println("test fail");
		}
		 */
		 //script to count no of links present in page
	List<WebElement> links = driver.findElements(By.tagName("a"));
	//System.out.println(links.size());
	
	//script to print all links present in page
	/*for(WebElement element : links) {
		System.out.println(element.getText());
	}*/
	//script to check a link present in a page or not?
	driver.get("https://www.google.com");
	
	 String link_tobe_check = "Demo";
	try {
		if (driver.findElement(By.linkText(link_tobe_check)).isDisplayed()) {
			System.out.println("test pass");
		}
		
	} catch (Exception e) {
		System.out.println("test fail");
	}
	}
	}

