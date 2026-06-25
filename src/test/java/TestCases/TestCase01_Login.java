package TestCases;

import org.testng.annotations.Test;

import BaseTest.BaseClass;
import PageObject.LoginPage;

public class TestCase01_Login extends BaseClass {
	LoginPage lp;

	@Test
	public void setloginDetails() {
		lp = new LoginPage(driver);
		lp.setUserName("standard_user");
		lp.setPassword("secret_sauce");
		lp.loginClick();
	}

}
