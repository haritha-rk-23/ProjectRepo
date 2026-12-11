package testcases;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TC004_TakingScreenshots {

	public static void main(String[] args) throws IOException {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/button");
		
		//Taking screenshot of the current page  => driver.getScreenshotAs will be used
		
		File source = driver.getScreenshotAs(OutputType.FILE);
		File destination = new File("./screenshots/image1.png");
		FileHandler.copy(source, destination);
		
		//Taking Screenshot of particular element => elementName.getScreenshotAs will be used
		
		WebElement element = driver.findElementById("home");
		
		File source2 = element.getScreenshotAs(OutputType.FILE);
		File destination2 = new File("./screenshots/image2.png");
		FileHandler.copy(source2, destination2);
		
		//Taking Screenshot of particular section => elementName.getScreenshotAs will be used
		

		WebElement section = driver.findElementByXPath("(//div[@class='md:col-span-3'])[1]");
		
		File source3 = section.getScreenshotAs(OutputType.FILE);
		File destination3 = new File("./screenshots/image3.png");
		FileHandler.copy(source3, destination3);
		
		driver.quit();
	}

}
