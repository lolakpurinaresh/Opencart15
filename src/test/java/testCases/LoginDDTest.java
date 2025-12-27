package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import utilities.DataProviders;

public class LoginDDTest extends BaseClass {
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="Dataproviders")
	public void verify_loginDDT(String email, String pwd, String exp) {
		
		try {
		logger.info("-------------------Execution stated-------------------");
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clicksubmit();
		
		MyAccount mat= new MyAccount(driver);
		boolean target_page = mat.myAccountVerification();
		
		if(exp.equalsIgnoreCase("Valid")) {
			if(target_page==true) {
				mat.logoutaction();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid")) {
			if(target_page == true) {
				mat.logoutaction();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("-------------------Execution Finished-------------------");	
	}
}
