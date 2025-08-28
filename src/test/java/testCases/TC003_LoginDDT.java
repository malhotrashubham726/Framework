package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="DataDriven") // Getting data provider from different class 
	public void verify_loginDDT(String email, String pwd, String exp) {
		logger.info("*** Starting TC003_LoginDDT ***");
		
		try {
			// Home page
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
						
			// Login page
			LoginPage logPage=new LoginPage(driver);
			logPage.setEmail(email);
			logPage.setPassword(pwd);
			logPage.clickLogin();
						
			// MyAccount Page
			MyAccountPage acPage=new MyAccountPage(driver);
			boolean targetPage=acPage.isMyAccountPageExists();
			
			/* Data is valid - login success - test pass - logout
			   Data is valid - login failed - test fail
			   
			   Data is invalid - login success - test fail - logout
			   Data is invalid - login failed - test pass
			 */
			
			if(exp.equalsIgnoreCase("Valid")) {
				if(targetPage) {
					acPage.clickLogout();
					Assert.assertTrue(true);
				}
				
				else {
					Assert.assertTrue(false);
				}
			}
			
			else if(exp.equalsIgnoreCase("Invalid")) {
				if(targetPage) {
					acPage.clickLogout();
					Assert.assertTrue(false);
				}
				
				else {
					Assert.assertTrue(true);
				}
			}
		}
		
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("*** Finished TC003_LoginDDT ***");
	}
}
