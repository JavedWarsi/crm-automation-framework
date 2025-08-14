package clndr_gen_utility;



//import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.WebDriverWait;


public class WebDriverUtility {
	
	WebDriver driver = null;
	   Actions act ;
	
	public WebDriver launchBrowser(String browser) {
        WebDriver driver = null;
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        return driver;
    }

	
	   public WebDriverUtility(WebDriver driver) {
	   this.driver = driver;            // this key word define the current object
	   this.act = new Actions(driver);

}

	
//  closing browser
	   
	  public void closingBrowser() {

		  driver.quit();
	  }

	  
	  

}
