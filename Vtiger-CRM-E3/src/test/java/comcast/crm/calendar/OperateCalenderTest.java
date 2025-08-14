package comcast.crm.calendar;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
//import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import clndr_gen_utility.FileUtility;
import clndr_gen_utility.WebDriverUtility;
import objectRepository.CalendarPage;
import objectRepository.HomePage;
//import objectRepository.LoginPage;
import objectRepository.LoginPage;

//import task_gen_utility.FileUtility;
//import task_gen_utility.WebDriverUtility;

public class OperateCalenderTest {
	
	@Test
//	public static void main(String[] args) 
	public void OperCalender() throws IOException, InterruptedException 
	{
		System.out.println("This is my main project...!");
		
		 	FileUtility fLib = new FileUtility();
		 	String BROWSER = fLib.getDataFromPropertiesFile("bro");
			System.out.println(BROWSER);
			String URL = fLib.getDataFromPropertiesFile("url");
			System.out.println(URL);
			String USERNAME = fLib.getDataFromPropertiesFile("un");
			System.out.println(USERNAME);
			String PASSWORD = fLib.getDataFromPropertiesFile("pwd");
			System.out.println(PASSWORD);
			
			
			WebDriver driver = new ChromeDriver();
			WebDriverUtility wLib = new WebDriverUtility(driver);
//	        WebDriver driver = wLib.launchBrowser(BROWSER);
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

			
		   	driver.get(URL);
			
			LoginPage lp = new LoginPage(driver);
			WebElement un = lp.getUsername();
			un.sendKeys(USERNAME); 
			WebElement pwd = lp.getpassword();
			pwd.sendKeys(PASSWORD); 
			WebElement lbtn = lp.getSubmit();
			lbtn.click();
			
			
			HomePage hp = new HomePage(driver);
			WebElement clndr = hp.getCalendar();
			clndr.click();
	        
		
//		step 1: get the java representation obj of the physical file 
//		FileInputStream fis = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\commanData.properties");
		
//		step 2: by using the obj of property class call load() and load all keys
//		Properties pObj = new Properties();
//		pObj.load(fis);

//		step 3: by using getProperties() 
//		String BROWSER = pObj.getProperty("bro");
//		System.out.println(BROWSER);
//		String URL = pObj.getProperty("url");
//		System.out.println(URL);
//		String USERNAME = pObj.getProperty("un");
//		System.out.println(USERNAME);
//		String PASSWORD = pObj.getProperty("pwd");
//		System.out.println(PASSWORD);
		
//		WebDriver driver = null;
//		if (BROWSER.equals("chrome")) {
//			driver = new ChromeDriver();
//		}
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		
//		driver.get(URL);
//		WebElement un = driver.findElement(By.name("user_name"));
//		un.sendKeys(USERNAME);                                          //enter user Name
//		
//		WebElement pwd = driver.findElement(By.name("user_password"));
//		pwd.sendKeys(PASSWORD);                                         //enter Password
//		
//		driver.findElement(By.id("submitButton")).click();
		
//		=====================excute realtime scripts start point===================================================
		
//		driver.findElement(By.linkText("Calendar")).click();
		hp.getCalendar();
		
		
		CalendarPage cp = new CalendarPage(driver);
		cp.getNext();
		cp.getPrev();
		
		// step 4: 1 Verify current month (July 2025)
        String currentMonth = driver.findElement(By.xpath("//td[@class='calendarNav']")).getText();
        System.out.println("Current Month: " + currentMonth);	
        
        // Step 5: Verify current month
        if (currentMonth.contains("July 2026")) {
            System.out.println("Passed: Calendar loaded with current month.");
        } else {
            System.out.println("Current month." + currentMonth);
        }
        
//        driver.findElement(By.linkText("Calendar")).click();
		

		// Step 6: Read first row only from Excel
		FileInputStream fis2 = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);  //create() will not create anything it open the excel file in read mode 
//        EUtility eLib = new ExcelUtility();
//        String excelPath = "D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx";
//        String value = fLib.getDataFromExcelFile(excelPath, "calendar", 1, 0);
//        System.out.println("Excel Value: " + value);
		
		 // Access "calendar" sheet safely
        Sheet sh = wb.getSheet("calendar");
        if (sh == null) {
            System.out.println("Sh 'calendar' not found.");
            wb.close();
            driver.quit();
            return;
        }
		
		String value = wb.getSheet("calendar").getRow(1).getCell(0).getStringCellValue();
		System.out.println(value);

		//step 7(2): Write to file
		// Create row and cell
        Row row = sh.createRow(1);  // 2nd row (index starts at 0)
        Cell cell = row.createCell(0); // 1st column
        cell.setCellValue("walkininterview ho....");

//        Row row2 = sh.createRow(2);  // 3rd row (index starts at 0)
//        Cell cell2 = row.createCell(0); // 1st cell
//        cell.setCellValue("walkininterview ho gyaaa....");
//
//        Row row3 = sh.createRow(1);  // 2nd row (index starts at 0)
//        Cell cell3 = row.createCell(2); // 3rd cell
//        cell.setCellValue("10:30 AM");

		
     //step 7(2): Write to file
//        FileOutputStream fos = new FileOutputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx");
//        wb.write(fos);
//        fos.close();
//        wb.close();
     
//		WebElement addm = driver.findElement(By.className("calAddButton"));
//		Actions act1 = new Actions(driver);
//		act1.moveToElement(addm).build().perform();
//		driver.findElement(By.id("addmeeting")).click();
		
		
//		driver.findElement(By.xpath("//input[@name='subject']")).sendKeys(value);
		
//		driver.findElement(By.id("jscal_trigger_due_date")).click();
//		driver.findElement(By.name("due_date")).sendKeys("2025-07-18");
		
//		driver.findElement(By.xpath("//input[@name='eventsave']")).click();
		
		
//		Thread.sleep(5000);
//        month Next and prev ====================================
        
        // step 7: 2 Navigate to previous month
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
        
//      month Next and prev end ====================================
        
//      Year Next and prev pending====================================
        
        
//		===============Excute Realtime scripts end point========================================================
		hp.signOutLink();
		
		Reporter.log("This work as requirment..",true);
//		sign out from the Vtiger CRM
//		WebElement signout = driver.findElement(By.xpath("//img[contains(@src,'themes/softed/images/user.PNG')]"));
//		Actions act = new Actions(driver);
//		act.moveToElement(signout).build().perform();
//		WebElement sout = driver.findElement(By.linkText("Sign Out"));
//		sout.click();
		
		Thread.sleep(2000);
		driver.quit();
	}
}
