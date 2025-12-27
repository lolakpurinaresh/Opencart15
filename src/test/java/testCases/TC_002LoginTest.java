package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;


public class TC_002LoginTest extends BaseClass{
	@Test(groups={"Sanity","Regression"})
	public void login_verification() {
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clicksubmit();
		
		MyAccount mat= new MyAccount(driver);
		Assert.assertEquals(mat.myAccountVerification(), true);
		}
		catch (Exception e) {
			Assert.fail();
		}
	
	}

}
