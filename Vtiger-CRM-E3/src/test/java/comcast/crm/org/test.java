package comcast.crm.org;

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
import org.openqa.selenium.interactions.Actions;

import generic_utility.FileUtility;

public class test {
	public static void main(String[] args) throws IOException, InterruptedException {
		
		System.out.println("this is myTest.java file org ");
		
//		get data from Prop file by method
		FileUtility FUtil = new FileUtility();
		

		String BROWSER = FUtil.getDataFromPropFile("bro");
		System.out.println(BROWSER);
		
//		get data from excel file
		
		String sheetname = FUtil.getDataFromExcelFile("calendar", 1, 0);
		System.out.println(sheetname);
		
//		step 3: by using getProperties() 
//		String BROWSER = pObj.getProperty("bro");
		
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
		
//		driver.get(URL);
//		WebElement un = driver.findElement(By.name("user_name"));
//		un.sendKeys(USERNAME);                                          //enter user Name
		
//		WebElement pwd = driver.findElement(By.name("user_password"));
//		pwd.sendKeys(PASSWORD);                                         //enter Password
		
//		driver.findElement(By.id("submitButton")).click();
		
//		=====================excute realtime scripts start point===================================================
		
//		driver.findElement(By.linkText("Calendar")).click();
		
		// step 4: 1 Verify current month (July 2025)
//        String currentMonth = driver.findElement(By.xpath("//td[@class='calendarNav']")).getText();
//        System.out.println("Current Month: " + currentMonth);	
        
        // Step 5: Verify current month
//        if (currentMonth.contains("July 2026")) {
//            System.out.println("Passed: Calendar loaded with current month.");
//        } else {
//            System.out.println("Current month." + currentMonth);
//        }
        
//        driver.findElement(By.linkText("Calendar")).click();
		

		// Step 6: Read first row only from Excel
//		FileInputStream fis2 = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx");
//		Workbook wb = WorkbookFactory.create(fis2);  //create() will not create anything it open the excel file in read mode 
		
		
		 // Access "calendar" sheet safely
//        Sheet sh = wb.getSheet("calendar");
//        if (sh == null) {
//            System.out.println("Sh 'calendar' not found.");
//            wb.close();
//            driver.quit();
//            return;
//        }
		
//		String value = wb.getSheet("calendar").getRow(1).getCell(0).getStringCellValue();
//		System.out.println(value);

		//step 7(2): Write to file
		// Create row and cell
//        Row row = sh.createRow(1);  // 2nd row (index starts at 0)
//        Cell cell = row.createCell(0); // 1st column
//        cell.setCellValue("walkininterview ho....");

     //step 7(2): Write to file
//        FileOutputStream fos = new FileOutputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx");
//        wb.write(fos);
//        fos.close();
//        wb.close();
//		===============Excute Realtime scripts start point========================================================
        
       
//		===============Excute Realtime scripts end point========================================================
		
		
//		sign out from the Vtiger CRM
//		WebElement signout = driver.findElement(By.xpath("//img[contains(@src,'themes/softed/images/user.PNG')]"));
//		Actions act = new Actions(driver);
//		act.moveToElement(signout).build().perform();
		
//		WebElement sout = driver.findElement(By.linkText("Sign Out"));
//		sout.click();
		
		Thread.sleep(2000);
//		driver.quit();
		
	}

}
