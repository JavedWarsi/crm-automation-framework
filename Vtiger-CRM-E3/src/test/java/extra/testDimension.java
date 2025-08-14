package extra;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class testDimension {
	
	
	@Test(dataProvider = "getData")
	public void loginfb(String user, String password) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys(user);
		driver.findElement(By.id("pass")).sendKeys(password);
		
		driver.findElement(By.name("login")).click();
		
		Reporter.log("excute using Data Provider... ",true);
		driver.quit();
	}

	@DataProvider
	public Object getData() {
		Object[][] students = new Object[4][2];
		
		
		students[0][0] = "kallu";
		students[0][1] = "kaliya";
		
		students[1][0] = "dingaa";
		students[1][1] = "dinganiya";
		
		students[2][0] = "Pappu";
		students[2][1] = "pappuuuni";
		
		students[3][0] = "kallu2";
		students[3][1] = "kaliya2";
		
		return students;
	}
	
}
