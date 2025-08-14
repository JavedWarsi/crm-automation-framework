package base_Utility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;

import clndr_gen_utility.FileUtility;
import clndr_gen_utility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class baseClass2 {
	
	public WebDriver driver = null;
	
	FileUtility fLib = new FileUtility();
	
	
	
//	HomePage hp = new HomePage();
	
	@BeforeSuite
	public void conDB() {
		System.out.println("connect to DB + repo Config.......");
	}
	
	@BeforeTest
	public void setupTestD() {
		System.out.println("Set Up Test DATA.........");
	}
	
	@BeforeClass
	public void openBro() throws IOException {
		System.out.println("open Browser...");
//		driver = new ChromeDriver();
//		driver.get("http://49.249.28.218:8888/");

//		WebDriver driver = new ChromeDriver();

//        WebDriver driver = wLib.launchBrowser(BROWSER);
//		this.driver = driver;
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

//	   	public String URL;
//		driver.get(URL);
//		driver.get("http://49.249.28.218:8888/");
		
		
//		 System.out.println("open Browser...");

		    // Get browser from properties file
		    String BROWSER = fLib.getDataFromPropertiesFile("bro");

		    // Initialize WebDriver based on browser type
		    if (BROWSER.equalsIgnoreCase("chrome")) {
		        driver = new ChromeDriver();
		    } else {
		        System.out.println("Browser not supported!");
		        return;
		    }

		    // Maximize and set timeout
		    driver.manage().window().maximize();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		    // Open the URL
		    String URL = fLib.getDataFromPropertiesFile("url");
		    driver.get(URL);

	}
	
	@BeforeMethod
	public void login() throws IOException {
		System.out.println("Login in webApp");
		
		
	 	String BROWSER = fLib.getDataFromPropertiesFile("bro");
		System.out.println(BROWSER);
		String URL = fLib.getDataFromPropertiesFile("url");
		System.out.println(URL);
		String USERNAME = fLib.getDataFromPropertiesFile("un");
		System.out.println(USERNAME);
		String PASSWORD = fLib.getDataFromPropertiesFile("pwd");
		System.out.println(PASSWORD);
		
		
		LoginPage lp = new LoginPage(driver);
		WebElement un = lp.getUsername();
		un.sendKeys(USERNAME); 
		WebElement pwd = lp.getpassword();
		pwd.sendKeys(PASSWORD); 
		WebElement lbtn = lp.getSubmit();
		lbtn.click();
		
		
		
//		
//		driver.findElement(By.name("user_name")).sendKeys("admin");
//		driver.findElement(By.name("user_password")).sendKeys("admin");
//		driver.findElement(By.id("submitButton")).click();
	}
	
//	@Test
//	public void performTest() {
//		System.out.println("run successfully..");
//	}
	
	@AfterMethod
	public void logOut() {
		System.out.println("log out to web");
		
		HomePage hp = new HomePage(driver);
		hp.signOutLink();
		
//		Thread.sleep(2000);
		
	}
	
	@AfterClass
	public void closeBro() {
		System.out.println("close the browser..");
//		Reporter.log("This work as requirment..",true);
		driver.quit();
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
