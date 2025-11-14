package FunctionTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserNavigationControl {

	public static void main(String[] args) throws InterruptedException  {
		
		System.out.println("Hello Team, Welcome to Selenium Learning");
		
		/* ---- 1. WebDriver Define ---- */
		
		/* Second way ===> Define WebDriver with chromeoption */
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		System.out.println("Second way :- browser opened successfully");
	    
		
		/* ---- 2. WebDriver Methods ---- */
	
		// 1. Browser Navigation & Control 
		
		driver.get("https://qa.bmchealth.in/");
		//driver.navigate().to("https://qa.bmchealth.in/");
		
		
		driver.getCurrentUrl();
		System.out.println("Current url is:"+driver.getCurrentUrl());
				
		driver.getTitle();
		System.out.println("Title is:"+driver.getTitle());
		
		driver.navigate().refresh();
		System.out.println("Refresh successfully");
		
		Thread.sleep(5000);
		driver.navigate().to("https://www.google.com/");
		System.out.println("Navigate to google site");
		
		
		Thread.sleep(5000);
		driver.navigate().back(); 
		System.out.println("It is navigate to back to => Artem URL");
		
		Thread.sleep(5000);
		driver.navigate().forward(); 
		System.out.println("It is navigate to forward => Google URL");

		// Close browser
		
		driver.close();
		//driver.quit();
			
			
	}	
	}
