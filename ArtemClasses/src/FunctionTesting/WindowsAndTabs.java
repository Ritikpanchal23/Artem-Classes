package FunctionTesting;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;

public class WindowsAndTabs {

public static void main(String[] args) throws InterruptedException {
		
		System.out.println("Hello Team, Welcome to Selenium Learning");
		
		/* ---- 1. WebDriver Define ---- */
		
		/* Second way ===> Define WebDriver with chromeoption */
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		System.out.println("Second way :- browser opened successfully");
	    
		
		/* ---- 2. WebDriver Methods ---- */
	
		driver.get("https://qa.bmchealth.in/");
		
		// 2. Window & Tabs 
	    
		Thread.sleep(5000);
		driver.manage().window().maximize();
		//driver.manage().window().fullscreen();
		System.out.println("Browser maximize successfully");
		
		Thread.sleep(5000);
		driver.manage().window().minimize();
		System.out.println("Browser minimize successfully");
		
		driver.getWindowHandle(); 
		System.out.println("Browser Get Window Handle Id : "+driver.getWindowHandle());
		
	
		Thread.sleep(5000);
        driver.switchTo().newWindow(WindowType.TAB);
        System.out.println("Browser Open New Tab successfully");
        
        // Navigate in new tab
        driver.get("https://www.google.com");

    	
		driver.getWindowHandles(); 
		System.out.println("Browser Get Multiple Window Handles Ids : "+driver.getWindowHandles());
		
		//driver.switchTo().window(windowId);
		
	
		// Close
	
		//driver.close();
		//driver.quit();
		
		
	
		
		
		
	}
}
