package qa.tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.LoginPageEvents;
import utils.ElementFetch;

public class TestCase1 extends BaseTest {
	
	ElementFetch ele = new ElementFetch();
	HomePageEvents homePage= new HomePageEvents();
	LoginPageEvents loginPage = new LoginPageEvents();
	
	
	
  @Test
  public void enteringCreds() {
	  
	  logger.info("Click on log-in btn");
	  homePage.signInButton();
	  
	  logger.info("Verify if LoginPage is Loaded ");
	  loginPage.verifyIfLoginPageIsLoaded();
	  
	  logger.info("Enter Credentials");
	  loginPage.enterCredentials();
	  
  }
  
  
}
