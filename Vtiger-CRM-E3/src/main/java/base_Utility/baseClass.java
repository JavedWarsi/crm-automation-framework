package base_Utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;

public class baseClass {
	
	public WebDriver driver;
	
	@BeforeSuite
	public void conDB() {
		System.out.println("connect to DB + repo Config");
	}
	
	@BeforeTest
	public void setupTestD() {
		System.out.println("Set Up Test DATA..");
	}
	
	@BeforeClass
	public void openBro() {
		System.out.println("open Browser...");
		driver = new ChromeDriver();
		driver.get("http://49.249.28.218:8888/");
	}
	
	@BeforeMethod
	public void login() {
		System.out.println("Login in webApp");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
	}
	
//	@Test
//	public void performTest() {
//		System.out.println("run successfully..");
//	}
	
	@AfterMethod
	public void logOut() {
		System.out.println("log out to web");
		driver.quit();
	}
	
	@AfterClass
	public void closeBro() {
		System.out.println("close the browser..");
	}
	
	@AfterTest
	public void closeTstD() {
		System.out.println("close tst Data.");
	}
	
	@AfterSuite
	public void closDB() {
		System.out.println("disconnect to DB + Repo backup");
	}
}
