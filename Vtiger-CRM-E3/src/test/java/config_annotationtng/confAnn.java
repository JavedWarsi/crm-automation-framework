package config_annotationtng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class confAnn {

	
	@BeforeSuite
	public void connToDB() {
//		System.out.println("suit k phle....");
		System.out.println("connect to DB..");
	}
	
	@BeforeTest
	public void setUpTestData() {
//		System.out.println("test k phle.....");
		System.out.println("setup test data.");
	}
	
	
	@BeforeClass
	public void launchBro() {
//		System.out.println("class k phle....");
		System.out.println("launchbrowser....");
	}
	
	@BeforeMethod
	public void loginToApp() {
//		System.out.println("method se phle....");
		System.out.println("Login to app...");
	}
	
	@Test
	public void testCaseEX() {
//		System.out.println("main method.....!");
		System.out.println("run all the test cases....");
		
	}

	@AfterMethod
	public void logOutToApp() {
//		System.out.println("method ke baad...... ");
		System.out.println("Log out to App");
		
	}
	
	@AfterClass
	public void closeBro() {
//		System.out.println("class k baaad .........");
		System.out.println("close & quit to Browser");
		
	}
	
	@AfterTest
	public void clearTestData() {
//		System.out.println("test k baad ---");
		System.out.println("clear Test Data....");
	}
	
	@AfterSuite
	public void disconToDB() {
//		System.out.println("suite k baad ...  lasttt");
		System.out.println("Disconnect to DB...");
		
	}
	
	
}
