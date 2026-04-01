package Capstone.AutomationPractice16;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {
public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\AutomationPractice16\\src\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		WebElement en = driver.findElement(By.name("enter-name"));
		en.sendKeys("Ali");
		Thread.sleep(3000);
		//WebElement at = driver.findElement(By.id("alertbtn"));
		//at.click();
		Thread.sleep(6000);
		WebElement conf = driver.findElement(By.id("confirmbtn"));
		conf.click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
	
		

	}

}
