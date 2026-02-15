package mangeshrane.pageobjects;

import org.testng.Assert;
import org.testng.annotations.Test;

import mangeshrane.TestComponents.BaseTest;

public class ErrorValidationTest extends BaseTest{

	@Test
	public void loginErrorValidation()
	{
		landingPage.loginApplication("Test@testingmail.com", "test111");
		Assert.assertEquals("Incorrect username & password", landingPage.getErrorMessage());
	}
}
