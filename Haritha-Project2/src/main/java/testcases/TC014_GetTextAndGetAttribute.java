package testcases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class TC014_GetTextAndGetAttribute {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/edit");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			
		//getText() => gives the visible text 
		
        WebElement header = driver.findElement(By.xpath("//h1"));
		
        System.out.println("Header: "+header.getText());
        
        String text = header.getText();
        
        Assert.assertEquals(text, "Input");
        
        //To get all text available in certain section
        //Our located element & its all inner text will be retrieved
        
        String cardContent = driver.findElement(By.xpath("//div[@class='space-y-6']")).getText();
        
        System.out.println("All text: "+cardContent);
        
        System.out.println();
        
        //getAttribute() => gives the value inside any attribute that we specify
        
        WebElement ele = driver.findElement(By.xpath("//input[@id='join']"));
        String value = ele.getAttribute("value");
        System.out.println("Value is: "+value);
        
        System.out.println("Placeholder: "+driver.findElement(By.xpath("//input[@id='fullName']")).getAttribute("placeholder"));
        
        driver.quit();
	}

}
