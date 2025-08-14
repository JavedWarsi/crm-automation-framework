package extra;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetDataFromPropFile {
	public static void main(String[] args) throws IOException {
		
		
//		step 1: get the java representation obj of the physical file 
		FileInputStream fis1 = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\commanData.properties");
		
//		step 2: by using the obj of property class call load() and load all keys
		Properties pObj = new Properties();
		pObj.load(fis1);

//		step 3: by using getProperties() 
		String BROWSER = pObj.getProperty("bro");
		System.out.println(BROWSER);
		String URL = pObj.getProperty("url");
		System.out.println(URL);
		String USERNAME = pObj.getProperty("un");
		System.out.println(USERNAME);
		String PASSWORD = pObj.getProperty("pwd");
		System.out.println(PASSWORD);
		
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(URL);
		WebElement un = driver.findElement(By.name("user_name"));
		un.sendKeys(USERNAME);                                          //enter user Name
		
		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd.sendKeys(PASSWORD);                                         //enter Password
		
		driver.findElement(By.id("submitButton")).click();
		
		FileInputStream fis2 = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		
		String value = wb.getSheet("org").getRow(1).getCell(0).getStringCellValue();
		System.out.println(value);
		
	}
}
