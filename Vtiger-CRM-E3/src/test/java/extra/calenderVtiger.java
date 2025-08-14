package extra;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

import objectRepository.CalendarPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class calenderVtiger {
//	public static void main(String[] args) throws IOException, InterruptedException 
	
	@Test
	public void calndrVtiger() throws InterruptedException, IOException
	{
		
		System.out.println("test project actions......-");
//		step 1: get the java representation obj of the physical file 
		FileInputStream fis = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\commanData.properties");
		
//		step 2: by using the obj of property class call load() and load all keys
		Properties pObj = new Properties();
		pObj.load(fis);

//		step 3: by using getProperties() 
		String BROWSER = pObj.getProperty("bro");
//		System.out.println(BROWSER);
		String URL = pObj.getProperty("url");
//		System.out.println(URL);
		String USERNAME = pObj.getProperty("un");
//		System.out.println(USERNAME);
		String PASSWORD = pObj.getProperty("pwd");
//		System.out.println(PASSWORD);
		
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
//		launchBrowser lb = new launchBrowser()
		
		driver.get(URL);
		
		LoginPage lp = new LoginPage(driver);
		WebElement un = lp.getUsername();
		un.sendKeys(USERNAME); 
		WebElement pwd = lp.getpassword();
		pwd.sendKeys(PASSWORD); 
		WebElement lbtn = lp.getSubmit();
		lbtn.click();
//		driver.navigate().refresh();
		
		
//		WebElement un = driver.findElement(By.name("user_name"));
//		un.sendKeys(USERNAME);                                          //enter user Name
//		
//		WebElement pwd = driver.findElement(By.name("user_password"));
//		pwd.sendKeys(PASSWORD);                                         //enter Password
//		
//		driver.findElement(By.id("submitButton")).click();
		
//		=====================excute realtime scripts start point===================================================
		
		//by doing with objectRepository--
		
		HomePage hp = new HomePage(driver);
		WebElement clndr = hp.getCalendar();
		clndr.click();
		
		//hardcoded ==========
//		driver.findElement(By.linkText("Calendar")).click();
//		// step 4: 1 Verify current month (July 2025)
//        String currentMonth = driver.findElement(By.xpath("//td[@class='calendarNav']")).getText();
//        System.out.println("Current Month: " + currentMonth);	
//        // Step 5: Verify current month
//        if (currentMonth.contains("July 2026")) {
//            System.out.println("Passed: Calendar loaded with current month.");
//        } else {
//            System.out.println("Current month." + currentMonth);
//        }      //end of hardcode
        
        
//        month Next and prev ====================================
		// step 6: 2 Navigate to previous month
		//by object Repository=========
		CalendarPage cp = new CalendarPage(driver);
		WebElement next = cp.getNext();
		next.click();
		
//		CalendarPage cp = new CalendarPage(driver);
		WebElement prev = cp.getPrev();
		prev.click();
		
		String prevMonth = driver.findElement(By.xpath("//td[@class='calendarNav']")).getText();
//		WebElement prevMonth = cp.getText();
//		prevMonth.getText();
		 if (prevMonth.contains("June 2025")) {
           System.out.println("Previous month loaded.");
       } else {
           System.out.println("prev month." + prevMonth);
       }
		
		
        // step 6: 2 Navigate to previous month (hard code start)
//        driver.findElement(By.xpath("//img[@src='themes/softed/images/cal_prev_nav.gif']")).click();
//        Thread.sleep(1000); // wait to load
//        String prevMonth = driver.findElement(By.xpath("//td[@class='calendarNav']")).getText();
//        System.out.println("Previous Month: " + prevMonth);
//        if (prevMonth.contains("June 2025")) {
//            System.out.println("Previous month loaded.");
//        } else {
//            System.out.println("prev month." + prevMonth);
//        }

        // step 7: 3 Navigate to next month
//        driver.findElement(By.xpath("//img[@src='themes/softed/images/cal_next_nav.gif']")).click(); // back to July
//        driver.findElement(By.xpath("//img[@src='themes/softed/images/cal_next_nav.gif']']")).click(); // now to August
//        Thread.sleep(1000);
//        String nextMonth = driver.findElement(By.xpath("//td[@class='calendarNav']")).getText();
//        System.out.println("Next Month: " + nextMonth);
//        if (nextMonth.contains("August 2025")) {
//            System.out.println(" Passed: Next month loaded.");
//        } else {
//            System.out.println("Next Month "+nextMonth);
//        }
        
//      month Next and prev end =============== (hard code start)=====================
        

        
        
//		===============Excute Realtime scripts end point========================================================
		
		 hp.signOutLink();
		
//		sign out from the Vtiger CRM
//		WebElement signout = driver.findElement(By.xpath("//img[contains(@src,'themes/softed/images/user.PNG')]"));
//		Actions act = new Actions(driver);
//		act.moveToElement(signout).build().perform();
		
//		WebElement sout = driver.findElement(By.linkText("Sign Out"));
//		sout.click();
		 System.out.println("console.....");
		 Reporter.log("reported by Javed.......", true);
		 
		Thread.sleep(2000);
		driver.quit();
	}
	
//	
}
