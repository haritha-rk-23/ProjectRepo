package testcases;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC015_ActiveElement {
	
	public static void main(String[] args) {

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://letcode.in/edit");

	//Active element -> where the cursor focus is set by default after the page loads. 
	//No need to inspect such element. We can switch to that element and intract
	
	WebElement activeElement = driver.switchTo().activeElement();
	activeElement.sendKeys("Hari");
	activeElement.sendKeys("Abi", Keys.TAB, "Success");
	
	driver.quit();
	
	}

}
