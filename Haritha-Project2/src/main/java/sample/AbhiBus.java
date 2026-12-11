package sample;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbhiBus {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/?msclkid=2a42c0f1b027161ea40babf98663adb9&utm_source=bing&utm_medium=cpc&utm_campaign=Abhibus_Brand_Main_16%2F11%2F26&utm_term=abhibus&utm_content=Brand_Core");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement source = driver.findElementByXPath("//input[@placeholder='Leaving From']");
		source.sendKeys("Chennai");
		Thread.sleep(3000);
		source.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		source.sendKeys(Keys.ENTER);
		
		WebElement destination = driver.findElementByXPath("//input[@placeholder='Going To']");
		destination.sendKeys("Bengaluru");
		Thread.sleep(3000);
		destination.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		destination.sendKeys(Keys.ENTER);
		
	}

}
