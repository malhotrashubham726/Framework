package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups= {"Sanity", "Master"})
	public void verify_login() {
		logger.info("*** Starting TC002_LoginTest ***");
		
		try {
			// Home page
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			// Login page
			LoginPage logPage=new LoginPage(driver);
			logPage.setEmail(propertyDetails.getProperty("email"));
			logPage.setPassword(propertyDetails.getProperty("password"));
			logPage.clickLogin();
			
			// MyAccount Page
			MyAccountPage acPage=new MyAccountPage(driver);
			boolean targetPage=acPage.isMyAccountPageExists();
			
			Assert.assertEquals(targetPage, true, "Login failed");
		}
		
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("*** Finished TC002_LoginTest ***");
	}
}
