package testcases;

import org.openqa.selenium.chrome.ChromeDriver;

public class TC002_NavigationCommands {
	
	public static void main(String[] args) {
			
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		
		//Navigate to the Url
		driver.get("https://letcode.in/button");
		
		//Print Button page Url
		String buttonPageUrl = driver.getCurrentUrl();
		System.out.println("Button page url = "+buttonPageUrl);
		
		//Clicking on Go to Home button
		driver.findElementById("home").click();
		
		//Print Home page Url
		String homePageUrl = driver.getCurrentUrl();
		System.out.println("Home page url = "+homePageUrl);
		
		//Coming back to button page using back() navigation
		driver.navigate().back();
		System.out.println("Return to Buttons page, url = "+driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println("Return to Home page, url = "+driver.getCurrentUrl());
		
		driver.navigate().refresh();
		System.out.println("Page is refreshed");
		
		driver.navigate().to("https://letcode.in/button");
		System.out.println("Navigated to Buttons page using driver nagivate to command.");
		
		driver.quit();
		
	}
}
