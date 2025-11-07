package rahulshettyacadey;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		System.setProperty("webdriver.chrome.whitelistedIps", "");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("harold_uruena@yahoo.com");
		driver.findElement(By.id("userPassword")).sendKeys("#Wonica123");
		driver.findElement(By.id("login")).click();
		//#Wonica123
		

	}
	

}
