package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups={"Regression", "Master"})
	public void verify_account_registration() { 
		logger.info("*** Starting TC001_AccountRegistrationTest ***");
		
		try {
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			logger.info("Clicked on My Account");
			hp.clickRegister();
			logger.info("Clicked on Register");
		
			AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
			logger.info("Providing Customer details");
			regpage.setFirstName(randomString(5).toUpperCase());
			regpage.setLastName(randomString(5).toUpperCase());
			regpage.setEmail(randomString(5) + "@gmail.com");
			regpage.setTelephone(randomNumber(10));
			
			String password=randomAlphaNumeric();
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			regpage.setPrivacyPolicy();
			regpage.clickContinue();
			
			logger.info("Validating expected message");
			String confmsg=regpage.getConfirmationMsg();
			
			if(confmsg.equals("Your Account Has Been Created!")) {
				Assert.assertTrue(true);
			}
			
			else {
				logger.error("Test Failed");
				logger.debug("Debug Logs...");
				Assert.assertFalse(true);
			}
		}
		
		catch(Exception e) {	
			Assert.fail();
		}
		
		logger.info("*** Finished TC001_AccountRegistrationTest ***");
		
	}
	
	
}
