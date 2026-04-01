package Capstone.AutomationPractice16;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IBrowser {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\AutomationPractice16\\src\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("http://www.amazon.com/");
		driver.manage().window().maximize();
		driver.navigate().back();
		Thread.sleep(6000);
		driver.navigate().forward();
		Thread.sleep(3000);
		String curl = driver.getCurrentUrl();
		System.out.println(curl);
		Thread.sleep(3000);
		String whandle = driver.getWindowHandle();
		System.out.println(whandle);
		Thread.sleep(3000);
		driver.close();

	}

}
