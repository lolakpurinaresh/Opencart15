package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy (xpath ="//a[@title='My Account']") WebElement myaccount_dropdown;
	
	@FindBy (xpath ="//a[text() = 'Register']") WebElement register_lnk;
	
	@FindBy (xpath ="//a[text() = 'Login']") WebElement login_lnk;
	
	
	public void clickMyaccount() {
		myaccount_dropdown.click();	
	}
		
	public void clickRegister() {
		register_lnk.click();
	}
	
	public void clickLogin() {
		login_lnk.click();
	}
}
