package comcast.crm.calendar;

//import java.io.FileInputStream;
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

import base_Utility.baseClass;
import base_Utility.baseClass2;
import clndr_gen_utility.FileUtility;
import clndr_gen_utility.WebDriverUtility;
import objectRepository.CalendarPage;
import objectRepository.HomePage;
//import objectRepository.LoginPage;
import objectRepository.LoginPage;

//import task_gen_utility.FileUtility;
//import task_gen_utility.WebDriverUtility;

public class OperateCalenderT2BaseClassConfigAnnot extends baseClass2 {

	@Test
//	public static void main(String[] args) 
	public void OperCalender() {
		System.out.println("This is my config annotation project...!");

//		=====================excute realtime scripts start point===================================================

		HomePage hp = new HomePage(driver);
		WebElement clndr = hp.getCalendar();
		clndr.click();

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

	}
}
