package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
//	need to initialize pointer top (it use to refresh the web page again and again), we never call a method outside of the method 
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
//	@FindBy(Locator Name = Locator Value)
	@FindBy(xpath = "//a[@href='index.php?module=Calendar&action=index']")
	private WebElement calendar;

	public WebElement getCalendar() {
		return calendar;
	}
	
	@FindBy(xpath = "//img[contains(@src,'themes/softed/images/user.PNG')]")
	private WebElement signoutIcon;
	
	public WebElement getSignOut() {
		return signoutIcon;
	}
	
	// Business Logic
    public void logout(WebDriver driver) {
        // Hover over the icon
        Actions act = new Actions(driver);
        act.moveToElement(signoutIcon).perform();

    }
	
	@FindBy(xpath ="//a[text()='Sign Out']")
	private WebElement signOutLink;
	
	public WebElement signOutLink() {
		return signOutLink;
	}
		
		
}
