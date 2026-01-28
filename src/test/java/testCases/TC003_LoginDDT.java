package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;
import utilities.DataProviders;

/*Data is valid - login success - test passed - logout
 * Data is valid - login fail - test failed
 * Data is invalid - login success - test failed - logout
 * Data is invalid - login fail - test pass
 * 
 */

public class TC003_LoginDDT extends BaseClass  {
//this parameter dataProviderClass we only have to provide if our dp is created in different package 	
	@Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class,groups="datadriven")
	public void verify_LoginDDT(String email, String pwd,String exp) {
		
		logger.info("****** TC003_LoginDDT *******");
		try {
	//Homepage
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	logger.info("****** Clicked on My Account Link ******");
	hp.clickLogin();
	logger.info("****** Clicked on Login Link ******");
	
	//Login page
	LoginPage lp = new LoginPage(driver);
	logger.info("****** Providing Login Details ******");
	lp.setEmail(email);
	lp.setPassword(pwd);
	lp.clickLogin();
	
	
	//MyAccount Page
	MyAccount ma = new MyAccount(driver);
	boolean targetPage = ma.isMyAccPageExist();
	
	if(exp.equalsIgnoreCase("Valid")) {
	//if data is valid  login is successful-test pass-logout	
		if(targetPage==true) {
			ma.clickLogout();
			Assert.assertTrue(true);
		}
		//if data is valid  login is unsuccessful-test failed		
		else {
			Assert.assertTrue(false);
		}
	}
	if(exp.equalsIgnoreCase("Invalid")) {
		//if the data is invalid login successfull - logout
		if(targetPage==true) {
			ma.clickLogout();
			Assert.assertTrue(false);
		}
		//if the data is invalid login unsuccessfull 	
		else {
			Assert.assertTrue(true);
		}
	}
		}
		catch(Exception e) {
			Assert.fail(); 
		}

		logger.info("****** Finished TC003_LoginDDT *******");
	}
	
}
