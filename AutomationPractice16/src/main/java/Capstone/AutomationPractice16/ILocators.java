package Capstone.AutomationPractice16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ILocators {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\AutomationPractice16\\src\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://www.amazon.com/");
		driver.manage().window().maximize();
		Thread.sleep(6000);
		WebElement search = driver.findElement(By.id("nav-search-submit-button"));
		search.click();
		Thread.sleep(6000);
		WebElement bseller = driver.findElement(By.linkText("Best Sellers"));
		bseller.click();
		Thread.sleep(6000);
		WebElement esdeals = driver.findElement(By.linkText("Early Spring Deals"));
		esdeals.click();
		Thread.sleep(6000);
		WebElement abasics = driver.findElement(By.partialLinkText("Basics"));
		abasics.click();
		Thread.sleep(6000);
		WebElement sbox = driver.findElement(By.name("field-keywords"));
		sbox.sendKeys("Computers");
		Thread.sleep(3000);
		

	}

}
