package Capstone.AutomationPractice16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDowns {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\AutomationPractice16\\src\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("http://output.jsbin.com/osebed/2");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement fr = driver.findElement(By.id("fruits"));
		Select st = new Select(fr);
		st.selectByVisibleText("Apple");
		if (st.isMultiple()){
			st.selectByVisibleText("Apple");
			st.selectByIndex(3);
			st.selectByValue("banana");
			}
		Thread.sleep(6000);
		driver.close();


	}

}
