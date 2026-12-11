package testcases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC005_HandlingAlerts {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/alert");
		
		//driver.switchTo().alert();
		/* NoAlertPresentException -> When we try to switch to alert before it appears */
		
		//Alerts Handling
		//1. Simple Alert - JavaScript Alert with only OK button
		
		driver.findElementById("accept").click();
		
		// driver.getCurrentUrl(); 
		/* UnhandledAlertException -> When we don't accept or dismiss or don't handle alert & proceed*/
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		System.out.println("Accepted simple alert");
		
		driver.findElementById("accept").click();
		driver.switchTo().alert().dismiss();
		System.out.println("Dismissed simple alert");
		
		//In internal logic there might be change if we dismiss this alert. 
		//But in UI for simple alert -> both accept & dismiss makes the alert disappear
		
		//2. Confirm Alert -> JS Alert with OK and CANCEL buttons
		
		driver.findElementById("confirm").click();
		driver.switchTo().alert().accept();
		System.out.println("Accepted confirm alert");
		System.out.println(driver.findElementByXPath("//div[@class='mt-3 text-xs text-slate-500']").getText());
		
		
		driver.findElementById("confirm").click();
		driver.switchTo().alert().dismiss();
		System.out.println("Dismissed confirm alert");
		System.out.println(driver.findElementByXPath("//div[@class='mt-3 text-xs text-slate-500']").getText());
		
		//3. Prompt Alert -> JS Alert with prompt to enter something
		
		driver.findElementById("prompt").click();
		driver.switchTo().alert();
		alert.sendKeys("Haritha");
		alert.accept();
		String name = driver.findElementById("myName").getText();
		System.out.println(name);
		
		
		//4. Modern Alert also known as Sweet Alert
		// This is a part of DOM only. We can handle it as usual since it is a web element. 
		driver.findElementById("modern").click();
		driver.findElementByXPath("//button[text()='×']").click();
		System.out.println("Handled Modern Alert");
		
		driver.quit();
	}

}
