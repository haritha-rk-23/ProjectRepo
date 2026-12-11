package testcases;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TC012_HandlingDropDowns {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/dropdowns");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement fruits = driver.findElementByCssSelector("#fruits");
		
		Select myFruits = new Select(fruits);
		//Select By Visible Text
		myFruits.selectByVisibleText("Apple");
		
		myFruits.selectByVisibleText("Banana");
		
		WebElement selectedFruit = myFruits.getFirstSelectedOption();
		System.out.println("Latest Selected Fruit: "+selectedFruit.getText());
		
		WebElement countries = driver.findElementByCssSelector("#country");
		
		Select myCountry = new Select(countries);
		//Select By Value
		myCountry.selectByValue("India");
		
		WebElement superheros = driver.findElementByCssSelector("#superheros");
		
		Select myHeros = new Select(superheros);
		
		//Select By Index
		myHeros.selectByIndex(0);
		
		myHeros.selectByValue("bt");
		
		myHeros.selectByVisibleText("Captain America");
		myHeros.selectByVisibleText("Captain Marvel");
		
		myHeros.deselectByValue("bt");
		
		//To get all selected options
		
		List<WebElement> allSelected = myHeros.getAllSelectedOptions();
		for(WebElement options : allSelected)
		{
			System.out.println(options.getText());
		}
		
		System.out.println("For Each:");
		//For Each Loop
		allSelected.forEach(i->System.out.println(i.getText()));
		
		System.out.println();
		//To get all available options
		List<WebElement> allOptions = myHeros.getOptions();
		System.out.println(allOptions.size());
		for(WebElement i : allOptions)
		{
			System.out.println(i.getText());
		}
		
		driver.quit();
	}
}
