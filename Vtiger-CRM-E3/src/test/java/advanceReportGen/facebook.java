package advanceReportGen;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Report;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class facebook {

	@Test
	public void adrep() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		ExtentSparkReporter spark = new ExtentSparkReporter("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\AdvanceReport\\adrepo1.html");
		spark.config().setDocumentTitle("this is my first Adv Report Gen.");
		spark.config().setReportName("VTiger CRM");
		spark.config().setTheme(Theme.DARK);
		
		ExtentReports report = new ExtentReports();
		report.attachReporter(spark);
		
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("OS", "windows");
		report.setSystemInfo("version", "12");
		report.setSystemInfo("IDE", "eclipseIDE");

		ExtentTest test = report.createTest("Method 1");
		test.log(Status.INFO, "This is information");
		test.log(Status.SKIP, "This is skipping");
		test.log(Status.WARNING, "This is warning");
		test.log(Status.PASS, "This is passing");
		test.log(Status.FAIL, "This is failing");
		
		
		report.flush();
	}

	
}
