package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC013_DisplayedEnabledSelected {

	public static void main(String[] args) {
	
		//Drive path specified at Path variable. So no need to use System.setProperty
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/edit");
		
		//To check if any element is Displayed in that page => isDisplayed()
		
		WebElement ele1 = driver.findElement(By.xpath("//input[@id='fullName']"));
		System.out.println("Is Displayed: "+ele1.isDisplayed());
		
		//To check if any element is intractable => isEnabled()
		
		System.out.println("Is Enabled: "+ele1.isEnabled());
		
		//To check if Radio button, check box is already selected or not => isSelected()
		driver.get("https://letcode.in/radio");
		WebElement ele2 = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
		
		boolean isSelected = ele2.isSelected();
		System.out.println("Is Selected: "+isSelected);
		
		driver.quit();
	}

}
