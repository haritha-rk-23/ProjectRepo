package sample;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/?utm_source=bing&utm_medium=cpc&utm_campaign=IN-Brand-KWs-South%20Zone&utm_adgroup=%5Bredbus%5D-Exact&utm_keyword=redbus&msclkid=ed0253f01a111364500d38f833c4c682&utm_term=redbus&utm_content=%5Bredbus%5D-Exact");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement source = driver.findElementByXPath("//input[@id='srcinput']");
		source.sendKeys("Chennai");
		Thread.sleep(3000);
		source.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		source.sendKeys(Keys.ENTER);
		
		WebElement destination = driver.findElementByXPath("//input[@id='destinput']");
		destination.sendKeys("Bengaluru");
		destination.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		destination.sendKeys(Keys.ENTER);
		
	}

}
