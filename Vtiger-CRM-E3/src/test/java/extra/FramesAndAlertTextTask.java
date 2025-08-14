package extra;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import task_gen_utility.FileUtility;
import task_gen_utility.WebDriverUtility;

public class FramesAndAlertTextTask {

	public static void main(String[] args) throws Exception {

        FileUtility fLib = new FileUtility();
        WebDriverUtility wLib = new WebDriverUtility();

        WebDriver driver = wLib.launchBrowser(fLib.getProperty("browser"));

        // ----------- Task 1: switchToFrame(index) -----------
        driver.get(fLib.getProperty("automationFramesURL"));
        wLib.switchToFrame(driver, 0);
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Text in frame by index");
        wLib.switchToDefault(driver);

        // ----------- Task 2: switchToFrame(nameOrId) -----------
        driver.get(fLib.getProperty("guru99FrameURL"));
        wLib.switchToFrame(driver, "a077aa5e");
        System.out.println("Task Successful : Switched using frame name Or Id");
        wLib.switchToDefault(driver);

        // ----------- Task 3: switchToFrame(WebElement) -----------
        driver.get(fLib.getProperty("automationFramesURL"));
        driver.findElement(By.xpath("//a[contains(text(),'Iframe with in an Iframe')]")).click();
        WebElement outerFrame = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
        wLib.switchToFrame(driver, outerFrame);
        WebElement innerFrame = driver.findElement(By.tagName("iframe"));
        wLib.switchToFrame(driver, innerFrame);
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Inside nested frame");
        wLib.switchToDefault(driver);

        // ----------- Task 4: getAlertText() -----------
        driver.get(fLib.getProperty("alertURL"));
        driver.findElement(By.id("alertButton")).click();
        wLib.waitForAlert(driver, 5);
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();

        driver.quit();
    }

}
