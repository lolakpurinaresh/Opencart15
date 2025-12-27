package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BasePage {

	public MyAccount(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//div[@id='content']/child::h2[1]") WebElement myAccount_txt;
	
	@FindBy(xpath = "//div[@class='list-group']/child::a[13]") WebElement logout_lnk;
	
	public boolean myAccountVerification() {
		boolean verification = myAccount_txt.isDisplayed();
		return verification;
	}
	
	public void logoutaction() {
		logout_lnk.click();
	}
}
