package Capstone.AutomationPractice16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Absolutes {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\AutomationPractice16\\src\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(6000);
		/*WebElement sbutton = driver.findElement(By.xpath("/html/body/div/header/div/div/div/div/form/div/div/span/input"));
		sbutton.click();*/
		WebElement emailf = driver.findElement(By.xpath("//input[@autocomplete='username webauthn']"));
		emailf.sendKeys("john@gmail.com");
		Thread.sleep(3000);
		WebElement pword = driver.findElement(By.xpath("(//input[@aria-invalid='false'])[2]"));
		pword.sendKeys("abcdefg");
		Thread.sleep(3000);
		WebElement log = driver.findElement(By.xpath("(//div[@role='none'])[1]"));
		log.click();
		Thread.sleep(3000);
		WebElement forgotPw = driver.findElement(By.xpath("//span[text()='Forgot password?']"));
		forgotPw.click();
		
		

	}

}
