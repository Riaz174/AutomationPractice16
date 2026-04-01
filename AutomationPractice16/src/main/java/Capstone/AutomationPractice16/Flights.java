package Capstone.AutomationPractice16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flights {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\AutomationPractice16\\src\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://www.budgetair.com/en_us");
		driver.manage().window().maximize();
		Thread.sleep(15000);
		WebElement flt = driver.findElement(By.linkText("Flights"));
		flt.click();
		Thread.sleep(10000);
		WebElement depdate = driver.findElement(By.xpath("//div[@aria-label='Departure date']"));
		depdate.click();
		Thread.sleep(6000);
		WebElement dactualdt = driver.findElement(By.xpath("(//div[@class='sc-1fzmr9c fwlMHL'])[46]"));
		dactualdt.click();
		Thread.sleep(6000);
		WebElement returning = driver.findElement(By.xpath("(//div[@aria-label='Return date'])[1]"));
		returning.click();
		Thread.sleep(6000);
		WebElement redate = driver.findElement(By.xpath("(//div[@class='sc-53vfpb gtFFlh'])[60]"));
		redate.click();
		Thread.sleep(6000);
		

	}

}
