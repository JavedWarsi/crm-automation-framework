package extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class testNGAnnotationsThreadP {

		@Test(invocationCount=10,threadPoolSize=3)
		public void create() throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			Reporter.log("create noida..", true);
			Thread.sleep(3000);
			driver.quit();
		}
		
		@Test(invocationCount=4)
		public void modify() {
			Reporter.log("modify noida......",true);
		}
		
		@Test(enabled=false)
		public void delete() {
			Reporter.log("Delete Noida....",true);
		}
}
