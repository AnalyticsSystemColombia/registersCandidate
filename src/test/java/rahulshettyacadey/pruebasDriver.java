package rahulshettyacadey;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;




public class pruebasDriver {
	
	public static void main(String[] args) {
	
	class ChromeTest {
	    WebDriver driver;
	    
	 
	    static void setupAll() {
	    	System.setProperty("webdriver.chrome.whitelistedIps", "");
	        WebDriverManager.chromedriver().setup();
	    }
	    
	    void setup() {
	        driver = new ChromeDriver();
	    }
	    
	    void teardown() {
	        driver.quit();
	    }
	    @Test
	    void testLogin() {
	    	//WebDriverManager.chromedriver().setup();
			//WebDriver driver = new ChromeDriver();
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://rahulshettyacademy.com/client");
			driver.findElement(By.id("userEmail")).sendKeys("harold_uruena@yahoo.com");
			driver.findElement(By.id("userPassword")).sendKeys("#Wonica123");
			driver.findElement(By.id("login")).click();
	    }
	}
	}
}

