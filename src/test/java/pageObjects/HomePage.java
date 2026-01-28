package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	//constructor
//from child class constructor that is HomePage we are invoking the parent class constructor here	
	public HomePage(WebDriver driver){
		super(driver);//passing the same driver to the parent class constructor
	}
	
	//locators
@FindBy(xpath="//span[normalize-space()='My Account']") WebElement lnkMyAccount;
@FindBy(xpath = "//a[normalize-space()='Register']") WebElement lnkRegister;
@FindBy(xpath="//a[normalize-space()='Login']") WebElement lnkLogin;	

	//Action methods

  public void clickMyAccount() {
	  lnkMyAccount.click();
  }
  
  public void clickRegister() {
	  lnkRegister.click();
  }
  
  public void clickLogin() {
	  lnkLogin.click();
  }


}
