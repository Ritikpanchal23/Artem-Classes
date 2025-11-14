package FunctionTesting;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumWebdriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
System.out.println("Hello Team, Welcome to Selenium Learning");
		
		/* ---- Define WebDriver [Two Methods] ---- */
		
		
		/* First way ===> Define WebDriver with specific browser to use/open  */
	//	WebDriver driver = new ChromeDriver();
	//	System.out.println("First way :- browser opened successfully");
		
	
		/* Second way ===> Define WebDriver with chromeoption */
		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--headless"); 
		options.addArguments("--disable-notifications");
		options.addArguments("--start-maximized");
		WebDriver newDriver = new ChromeDriver(options);
		System.out.println("Second way :- browser opened successfully");
		newDriver.close();

	}

}
/*

ChromeOptions Arguments (via addArguments)
---------------------------------------------------
--disable-notifications ==> Block all web notifications.
--disable-save-password-bubble ==> Block all save password bubble
--disable-popup-blocking ==> Disable popup blocking.
--disable-infobars ==> Remove info given for automation controller
--disable-extensions ==> Launch without extensions.
--incognito ==> Open browser in incognito/private mode.
--headless ==> Run Chrome without UI 
--start-maximized ==> Launch Chrome maximized.
--start-fullscreen ==> Open Chrome in full screen mode.
--remote-allow-origins=* ==> Allow cross-origin access (fix common Chrome 111+ issue).

*/
