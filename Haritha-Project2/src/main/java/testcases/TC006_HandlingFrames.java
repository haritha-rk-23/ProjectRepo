package testcases;

import org.openqa.selenium.chrome.ChromeDriver;

public class TC006_HandlingFrames {

	public static void main(String[] args) throws InterruptedException {
			
			System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
			ChromeDriver driver = new ChromeDriver();
			driver.get("https://letcode.in/frame");
			
			/* We can get into frame using int frameIndex 
			  (index starts from 0. Nested frame -> again index starts from 0) [or] 
			   String frameId/frameName [or] 
			   Webelement frameelement */
			
			driver.switchTo().frame(0); //Here int frameIndex is used
			driver.findElementByName("fname").sendKeys("Haritha");
			driver.findElementByName("lname").sendKeys("Rohit");
			
			
			//Getting inside the child frame in nested frames. So again index will start from 0.
		    
			driver.switchTo().frame(0);
			driver.findElementByXPath("//input[@name='email']").sendKeys("abcd2345@gmail.com");
					
			//One step back to previous frame 
			driver.switchTo().parentFrame();
			
			driver.findElementByName("lname").clear();
			driver.findElementByName("lname").sendKeys("R K");
			
			//To get out of all the frames and reach the main page in one line
			driver.switchTo().defaultContent(); 
			
			//If we comment above line then next line will give NoSuchElementException 
			// Since the control is still inside frame but we try to access main page element
			
			String value = driver.findElementByXPath("//h3[text()='Learning Points']").getText();
			System.out.println(value);
			
			driver.quit();

	}

}
