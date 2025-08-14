package comcast.crm.org;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateOrgTest {
	public static void main(String[] args) throws InterruptedException, IOException {

//		step 1: get the java representation obj of the physical file 
		FileInputStream fis = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\commanData.properties");
		
		
//		step 2: by using the obj of property class call load() and load all keys
		Properties pObj = new Properties();
		pObj.load(fis);

//		step 3: by using getProperties() 
		String BROWSER = pObj.getProperty("bro");
		System.out.println(BROWSER);
		String URL = pObj.getProperty("url");
		System.out.println(BROWSER);
		String USERNAME = pObj.getProperty("un");
		System.out.println(BROWSER);
		String PASSWORD = pObj.getProperty("pwd");
		System.out.println(BROWSER);
		
		
        WebDriver driver = new ChromeDriver();
//        driver.get("http://49.249.28.218:8888/");
        
        
        
        
        Thread.sleep(3000);
        driver.quit();
	}
}
