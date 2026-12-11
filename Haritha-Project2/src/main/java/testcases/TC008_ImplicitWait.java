package testcases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;

public class TC008_ImplicitWait {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/?utm_source=bing&utm_medium=cpc&utm_campaign=IN-Brand-KWs-South%20Zone&utm_adgroup=%5Bredbus%5D-Exact&utm_keyword=redbus&msclkid=ce0e29d7733913996db842d4d3a8c264&utm_term=redbus&utm_content=%5Bredbus%5D-Exact");
		
		//Implicit wait will be declared once but it will be applicable for all the elements below
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.findElementByXPath("//button[@aria-label= 'Account']").click();
		
		driver.findElementByXPath("//button[@aria-label='Log in']").click();
		
		boolean isDisplayed = driver.findElementByXPath("//input[@type='tel']").isDisplayed();
		System.out.println(isDisplayed);
		
		driver.quit();
		
	}

}
