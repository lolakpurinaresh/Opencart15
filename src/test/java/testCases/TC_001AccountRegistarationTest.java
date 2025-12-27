package testCases;


import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;

public class TC_001AccountRegistarationTest extends BaseClass{
		
		
		@Test(groups= {"Regression","Master"})
		public void registrationVerification() {
			try {
			logger.info("-------------STARTED TC_001AccountRegistarationTest-----------");
			HomePage hp = new HomePage(driver);
			logger.info("------------- CLICKED ON MY ACCOUNT-----------");
			hp.clickMyaccount();
			logger.info("------------- CLICKED ON REGISTER-----------");
			hp.clickRegister();
			
			RegisterPage r_page = new RegisterPage(driver);
			r_page.setFirstName(randomeString().toUpperCase());
			r_page.setLastName(randomeString().toUpperCase());
			r_page.setEmail(randomeString()+"@gmail.com");
			r_page.setTelephoneNum(randomeNumber());
			
			String password = randomeStringNumber();
			r_page.setPassword(password);
			r_page.setConfirmpasword(password);
			r_page.checkPrivacy();
			r_page.clickcontinue();
			String verification_msg = r_page.getConfirmationmsg();
			if(verification_msg.equals("Your Account Has Been Created!")) {
			//Assert.assertEquals(verification_msg, "Your Account Has Been Created!!");
				Assert.assertTrue(true);
			}
			else {
				logger.error("TEST FAILED");
				Assert.assertTrue(false);
			}
			
			}
			catch (Exception e) {
				
				Assert.fail();
			}
		}
			
		
		public String randomeString() {
			String generated_string = RandomStringUtils.randomAlphabetic(5);
			return generated_string;
		} 
		
		public String randomeNumber() {
			String generated_number = RandomStringUtils.randomNumeric(10);
			return generated_number;
		} 
		public String randomeStringNumber() {
			String generated_string = RandomStringUtils.randomAlphabetic(5);
			String generatednum = RandomStringUtils.randomNumeric(3);
			return (generated_string+"@"+generatednum);
		} 
}
