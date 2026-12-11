package testcases;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC003_HandlingButtons {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/button");
		
		//Get X and Y co-ordinates
		
		WebElement element1 = driver.findElementById("position");
		Point point = element1.getLocation();
		int x = point.getX();
		int y = point.getY();
		
		System.out.println("X=>"+x+" & Y=>"+y);
		
		//Find the color of the button
		
		WebElement element2 = driver.findElementById("color");
		String color = element2.getCssValue("background-color");
		
		System.out.println("Color: "+color);
		
		//Find the height & width of the button
		
		WebElement element3 = driver.findElementById("property");
		Rectangle rect = element3.getRect();
		Dimension dime = rect.getDimension();
		
		int width = dime.getWidth();
		int height = dime.getHeight();
		
		System.out.println("Dimension: "+dime);
		System.out.println("Width: "+width);
		System.out.println("Height: "+height);
		
		//We can directly get Height and Width from Rectangle itself without using Dimension
		
		System.out.println();
		
		System.out.println("Width: "+rect.getWidth()+" ||| Height: "+rect.getHeight());
	
		//Confirm whether the button is Disabled
		
		boolean status = driver.findElementById("isDisabled").isEnabled();
		
		System.out.println("Status isEnabled: "+status);
		
		driver.quit();
	}

}
