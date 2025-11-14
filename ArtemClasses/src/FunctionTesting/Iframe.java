package FunctionTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Iframe {
	
public static void main(String[] args) throws InterruptedException {
		
		/* ---- 1. WebDriver Define ---- */
		
		/* Second way ===> Define WebDriver with chromeoption */
		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		System.out.println("Second way :- browser opened successfully");
	    
		
		
		// ----- Open the local HTML file -----//
        driver.get("C:\\Users\\ARTEM/iframe_example.html");

        // ----- Switch to Iframe 1 -----//
        driver.switchTo().frame(0);
        WebElement input1 = driver.findElement(By.id("input1"));
        
        Thread.sleep(3000); 
        input1.sendKeys("Hello Frame 1!");
        System.out.println("Typed in Frame 1");
       

        // -----  Must Back to main page ------// 
        driver.switchTo().defaultContent();
        System.out.println("Back to parent page");
         

        // ----- Switch to Iframe 2 -----//
        Thread.sleep(3000);
        driver.switchTo().frame(1);
        WebElement input2 = driver.findElement(By.id("input2"));
        input2.sendKeys("Hello Frame 2!");
        System.out.println("Typed in Frame 2");
        

        //driver.close();


	}


}
