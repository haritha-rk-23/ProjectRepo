package testcases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TC010_DranAndDropBy {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/draggable/");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.switchTo().frame(0); //Inside this frame only drag and drop present
		
		WebElement source = driver.findElementById("draggable");
		
		int x = source.getLocation().getX();
		int y = source.getLocation().getY();
		
		Actions builder = new Actions(driver);
		
		builder.dragAndDropBy(source, x+50, y+70).perform();
		
		driver.quit();
	}

}
