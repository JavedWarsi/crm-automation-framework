package extra;

import java.lang.module.FindException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class facebook {

	
	@Test
	public void loginfb() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement un =driver.findElement(By.id("email"));
		un.sendKeys("admin");
		WebElement pwd = driver.findElement(By.id("pass"));
		pwd.sendKeys("admin@123");
		
		
	}
}
