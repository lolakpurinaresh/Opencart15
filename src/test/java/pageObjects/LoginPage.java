package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath = "//input[@name='email']") WebElement emailadd_txt;
	
	@FindBy (xpath = "//input[@name='password']") WebElement pass_txt;
	
	@FindBy (xpath = "//input[@value='Login']") WebElement login_btn;
	
	public void setEmail(String email) {
		emailadd_txt.sendKeys(email);
	}
	
	public void setPassword(String pass) {
		pass_txt.sendKeys(pass);
	}
	
	public void clicksubmit() {
		login_btn.click();
	}

}
