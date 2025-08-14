package extra;

import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class GetDatafromExcelForCalender {
	public static void main(String[] args)  throws IOException, InterruptedException {
		System.out.println("test project actions  calendar excel file get data......-");

		// Step 1: Load properties
		FileInputStream fis = new FileInputStream("D://Qspiders_Noida//JavaEclipsProgram//Vtiger-CRM-E3//src//test//resources//commanData.properties");
		Properties pObj = new Properties();
		pObj.load(fis);

		String BROWSER = pObj.getProperty("bro");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("un");
		String PASSWORD = pObj.getProperty("pwd");

		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);

		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		
//		=====================excute realtime scripts start point===================================================
		
		driver.findElement(By.linkText("Calendar")).click();
		
		// step 4: 1 Verify current month (July 2025)
        String currentMonth = driver.findElement(By.xpath("//td[@class='calendarNav']")).getText();
        System.out.println("Current Month: " + currentMonth);	
        
        // Step 5: Verify current month
        if (currentMonth.contains("July 2026")) {
            System.out.println("Passed: Calendar loaded with current month.");
        } else {
            System.out.println("Current month." + currentMonth);
        }        
        
		// Step 2: Read first row only from Excel
		FileInputStream fis2 = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		
		 // Access "calendar" sheet safely
        Sheet sh = wb.getSheet("calendar");
        if (sh == null) {
            System.out.println("Sheet named 'calendar' not found.");
            wb.close();
            driver.quit();
            return;
        }
		
		String value = wb.getSheet("calendar").getRow(1).getCell(0).getStringCellValue();
		System.out.println(value);

//		Row row = sh.getRow(1); // only second row
//		String title = row.getCell(0).getStringCellValue();
//		String date = row.getCell(1).getStringCellValue();
//		String time = row.getCell(2).getStringCellValue();

//		System.out.println("Creating Event: " + title + " | " + date + " | " + time);

		// Fill form in calendar
//		WebElement addm = driver.findElement(By.xpath("//img[contains(@src,'themes/softed/images/menuDnArrow.gif')]"));
//		Actions act1 = new Actions(driver);
//		act1.moveToElement(addm).build().perform();
//		driver.findElement(By.id("addmeeting")).click();
//		
		
//		driver.findElement(By.xpath("//input[@value='Add']")).click();
//		driver.findElement(By.name("subject")).sendKeys(title);
//		driver.findElement(By.name("date_start")).clear();
//		driver.findElement(By.name("date_start")).sendKeys(date);
//		driver.findElement(By.name("time_start")).clear();
//		driver.findElement(By.name("time_start")).sendKeys(time);
//		driver.findElement(By.name("button")).click();

		Thread.sleep(2000);
		wb.close();
		fis2.close();

		// Sign out
		WebElement signout = driver.findElement(By.xpath("//img[contains(@src,'themes/softed/images/user.PNG')]"));
		Actions act = new Actions(driver);
		act.moveToElement(signout).build().perform();
		driver.findElement(By.linkText("Sign Out")).click();
		Thread.sleep(2000);
		driver.quit();
	}
	
}
