package extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class DemoTestNG {

	@Test
	
	 public void openGoogle() throws InterruptedException {
//        driver.get("https://www.google.com");
		WebDriver driver = new FirefoxDriver();
        System.out.println("hii there this Test NG console");
        Thread.sleep(2000);
        driver.quit();
    }
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		System.out.println("hii there web report....");
		Thread.sleep(2000);
        driver.quit();
	}
	
}
