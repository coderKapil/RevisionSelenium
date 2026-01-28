package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends  BaseClass{

     @Test(groups={"regression","master"})
	public void verify_account_registration() {
    	 logger.info("****** Starting TC001_AccountRegistrationTest ******");
    	try {
    	 HomePage hp = new HomePage(driver);
    	 hp.clickMyAccount();
    	 logger.info("****** Clicked on My Account Link ******");
    	 hp.clickRegister();
    	 logger.info("****** Clicked on Register Link ******");
    	 AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
    	 logger.info("****** Providing Customer Details ******");
    	 regpage.setFirstName(randomString().toUpperCase());
    	 regpage.setLastName(randomString().toUpperCase());
    	 regpage.setEmail(randomString()+"@gmail.com");
    	 regpage.setphone(randomNumbers());
 //bcs password and confirmpassword both are same so we should first store password and then pass 
// the same password to password field as well as confirm password field   	 
    	 String password = randomAlphanumberic();
    	 
    	 regpage.setPassword(password);
    	 regpage.setConfirmPassword(password);
    	 regpage.clickPolicy();
    	 regpage.clickContinuebtn();
    	 logger.info("****** Validating Expected Message ******");
    	 String confMsg = regpage.getConfirmationMessage();
	     if(confMsg.equals("Your Account Has Been Created!")) {
	    	 Assert.assertTrue(true);
	     }
	     else {
	    	 logger.error("Test Failed");
	    	 logger.debug("Debug logs...");
	    	 Assert.assertTrue(false);
	     }
//    	 Assert.assertEquals(confMsg, "Your Accounts Has Been Created!");
    	}
    	catch(Exception e) {
    		Assert.fail();
    	}
    	logger.info("****** Finished TC001_AccountRegistrationTest ******");
     }
     
    
	
}
