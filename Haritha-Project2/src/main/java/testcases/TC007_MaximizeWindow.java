package testcases;

import org.openqa.selenium.chrome.ChromeDriver;

public class TC007_MaximizeWindow {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		
		/* To maximize window below mentioned command is used. 
		We can either do it just before or just after loading the URL */
		
		driver.manage().window().maximize();
		
		driver.get("https://letcode.in/frame");
		
		driver.quit();
		
	}

}
