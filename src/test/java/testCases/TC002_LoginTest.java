package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test(groups={"sanity","master"})
	public void verify_login() {
		logger.info("****** Starting TC002_LoginTest ******");
		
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
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		
		//MyAccount Page
		MyAccount ma = new MyAccount(driver);
		boolean targetPage = ma.isMyAccPageExist();
		if(targetPage==true) {
			System.out.println("Login successfull!!");
			Assert.assertTrue(true);
		}
		else {
			System.out.println("Login failed!!!");
			Assert.assertTrue(false);
		}
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("****** Finished TC002_LoginTest ******");
	}
}
