package Capstone.AutomationPractice16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDowns {
public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\AutomationPractice16\\src\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(6000);
		WebElement sel = driver.findElement(By.id("dropdown-class-example"));
		sel.click();
		Select st = new Select(sel);
		//st.selectByIndex(3);
		st.selectByValue("option2");
		Thread.sleep(6000);
		/*WebElement cnaccount = driver.findElement(By.xpath("//*[contains(text(),'Create new account')]"));
		cnaccount.click();
		Thread.sleep(3000);
		 WebElement bmonth = driver.findElement(By.xpath("//div[@class='xwoeoq x1s9qjmn x71vvrb x7gj0x1 x167l43f x11lwdb5 xfxe0gy x1szzd0g xh2argp x13fuv20 x18b5jzi x1q0q8m5 x1t7ytsu x178xt8z x1lun4ml xso031l xpilrb4 x9f619 x78zum5 xozqiw3 xcvrjo4 x1qughib x6ikm8r x10wlt62 xz9dl7a xsag5q8 xf7dkkf xv54qhq x1n2onr6 xh8yej3 x1ja2u2z xggcdpo xzxmhi2 x1bhcc0k x1poa18a']"));
		 bmonth.click();
		 Thread.sleep(3000);*/
						

		
	}

}
