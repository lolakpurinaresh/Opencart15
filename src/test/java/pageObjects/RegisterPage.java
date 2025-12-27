package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage{

	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath ="//input[@name='firstname']") WebElement firstname_txt;
	
	@FindBy (xpath ="//input[@name='lastname']") WebElement lastname_txt;
	
	@FindBy (xpath ="//input[@type='email']") WebElement email_txt;
	
	@FindBy (xpath ="//input[@name='telephone']") WebElement telephone_txt;
	
	@FindBy (xpath ="//input[@name='password']") WebElement password_txt;
	
	@FindBy (xpath ="//input[@name='confirm']") WebElement confirm_password_txt;
	
	@FindBy (xpath ="//input[@type='checkbox']") WebElement privacypolicy_chk;
	
	@FindBy (xpath ="//input[@type='submit']") WebElement continue_lnk;
	
	@FindBy (xpath ="//div[@id='content']/child::h1") WebElement confirm_msg;
	
	public void setFirstName(String fname) {
		firstname_txt.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		lastname_txt.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		email_txt.sendKeys(email);
	}
	
	public void setTelephoneNum(String teleno) {
		telephone_txt.sendKeys(teleno);
	}
	
	public void setPassword(String pwd) {
		password_txt.sendKeys(pwd);
	}
	
	public void setConfirmpasword(String cpwd) {
		confirm_password_txt.sendKeys(cpwd);
	}
	
	public void checkPrivacy() {
		privacypolicy_chk.click();
	}
	
	public void clickcontinue() {
		continue_lnk.click();
	}
	
	public String getConfirmationmsg() {
		try {
			return (confirm_msg.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}
		
	}
	
	
}
