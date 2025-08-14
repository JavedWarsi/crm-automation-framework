package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CalendarPage {

	public CalendarPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
//	@FindBy(xpath = "//td[@class='calendarNav']")
//	private WebElement prevMonth;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/cal_next_nav.gif']")
	private WebElement next;

	@FindBy(xpath = "//img[@src='themes/softed/images/cal_prev_nav.gif']")
	private WebElement prev;
	
//	@FindAll({
//				@FindBy(xpath = "//img[@src='themes/softed/images/cal_next_nav.gif']"),
//				@FindBy(xpath = "//img[@src='themes/softed/images/cal_prev_nav.gif']")
//	})
//	private WebElement prev;
//	private WebElement next;
	
	

//	public WebElement getText() {
//		return prevMonth;
//	}
	
	public WebElement getPrev() {
		return prev;
	}
	
	public WebElement getNext() {
		return next;
	}
	
	
}
