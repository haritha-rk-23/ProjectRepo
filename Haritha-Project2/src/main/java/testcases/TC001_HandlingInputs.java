package testcases;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC001_HandlingInputs {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		
		//Navigate to the url
		driver.get("https://letcode.in/edit");
		
		//Enter the name
		driver.findElementById("fullName").sendKeys("Hari");
		
		//Append Text and press TAB key
		driver.findElementById("join").sendKeys("tester", Keys.TAB);
		
		//Find the text
		String myValue = driver.findElementById("getMe").getAttribute("value");
		System.out.println("Text: "+myValue);
		
		//Clear the text
		driver.findElementById("clearMe").clear();
		
		//Check if the value is Disabled [Non-editable]
		boolean isEditable = driver.findElementById("noEdit").isEnabled();
		System.out.println("Is Editable: "+isEditable);
		
		//Check if the field is Read only
		String isReadOnly = driver.findElementById("dontwrite").getAttribute("readonly");
		System.out.println("Is Read Only: "+isReadOnly);
		
		//Close the browser
		driver.quit();
		
		
	}

}
