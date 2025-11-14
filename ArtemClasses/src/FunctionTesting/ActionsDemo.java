package FunctionTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {

	public static void main(String[] args) throws InterruptedException {

		/* ---- 1. WebDriver Define ---- */
		
		/* Second way ===> Define WebDriver with chromeoption */
		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		System.out.println("Second way :- browser opened successfully");
	    
	 
		// ----- Open the local HTML file -----//
        driver.get("C:\\Users\\ARTEM/actions_demo.html");
        
        // Create Actions object
        Actions actions = new Actions(driver);

       
        // 1. Move to element (Hover)
        WebElement hoverBox = driver.findElement(By.id("hoverBox"));
        
        Thread.sleep(3000);
        actions.moveToElement(hoverBox).perform();
        System.out.println("Mouse hovered");
        

        // 2. Drag and Drop using dragAndDrop()
        WebElement dragSource = driver.findElement(By.id("dragSource"));
        WebElement dropTarget = driver.findElement(By.id("dropTarget"));
        
        Thread.sleep(3000);
        actions.dragAndDrop(dragSource, dropTarget).perform();
        System.out.println("Dragged and dropped");
        

        // 3. Click and Hold, then Release
        Thread.sleep(3000);
        actions.clickAndHold(dragSource).perform();
        System.out.println("Click and hold on source");
        
        Thread.sleep(3000);
        actions.release().perform();
        System.out.println("Released mouse");
      
        // 4. Double-click
        Thread.sleep(3000);
        actions.doubleClick(hoverBox).perform();
        System.out.println("Double-clicked");
        

        // 5. Send Keys to input using Actions
        WebElement inputBox = driver.findElement(By.id("inputBox"));
        
        Thread.sleep(3000);
        actions.click(inputBox).sendKeys("Hello from Actions class!").perform();
        System.out.println("Typed into input box");
      
        // 6. Right-click
        Thread.sleep(3000);
        actions.contextClick(dropTarget).perform();
        System.out.println("Right-clicked");
      
        
        //driver.close();
        
	}

}