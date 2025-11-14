package FunctionTesting;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Alerts {

	public Alerts(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {

		/* ---- 1. WebDriver Define ---- */
		
		/* Second way ===> Define WebDriver with chromeoption */
		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		System.out.println("Second way :- browser opened successfully");
	    
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		// ---- --- Simple Alert - Get Text + Accept(Ok) -----------//
		
        WebElement JSAlert = driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
        JSAlert.click();
        System.out.println("JS Alert Clicked Successfully");
        
        
        // Create Alert object to switch
        Alert alert1 = driver.switchTo().alert();
        
        String Alert1Text = alert1.getText();
        System.out.println("Simple Alert Text Is : " + Alert1Text);
        
        Thread.sleep(3000);
        alert1.accept();

       
        // ------- Confirm Alert - Dismiss(Cancel) -------//
        
        WebElement JSConfirmAlert = driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));
        JSConfirmAlert.click();
        System.out.println("JS Confirm Alert Clicked Successfully");
        
        // Create Alert object to switch
        Alert alert2 = driver.switchTo().alert();
        
        Thread.sleep(3000);
        alert2.dismiss(); 
        
        // ------- Prompt Alert - Enter value + Accept(Ok) -------//
        
        WebElement JSPromptAlert = driver.findElement(By.xpath("//button[text()='Click for JS Prompt']"));
        JSPromptAlert.click();
        System.out.println("JS Prompt Alert Clicked Successfully");
        
        // Create Alert object to switch
        Alert alert3 = driver.switchTo().alert();
        
        Thread.sleep(3000);
        alert3.sendKeys("Riti k Panchal");
        
        Thread.sleep(2000);
        alert3.accept();


        driver.close();
        
	}

}