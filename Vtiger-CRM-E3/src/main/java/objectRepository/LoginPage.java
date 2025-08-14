package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
//	need to initialize pointer top (it use to refresh the web page again and again), we never call a method outside of the method 
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
//	@FindBy(Locator Name = Locator Value)
	@FindBy(name = "user_name")
	private WebElement username;
	
	@FindBy(name = "user_password")
	private WebElement password;
	
//	@FindBy(css = calue)
	@FindBy(id = "submitButton")
	private WebElement loginBtn;
	
	public WebElement getUsername() {
		return username;
	}
	public WebElement getpassword() {
		return password;
	}
	public WebElement getSubmit() {
		return loginBtn;
	}
	
}
