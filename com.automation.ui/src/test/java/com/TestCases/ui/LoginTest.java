package com.TestCases.ui;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class LoginTest extends TestBase {

	@Test(description = "Test Case2-Login User with correct email and password")
	public void validLogin() {
		assertEquals(homePage.verifyHomePageIsVisible().clickOnLogin().login("Automationmail1234@xyz.com", "Password")
				.getCurrentLoginUser(), "Mohammed1");
	}

	@Test(description = "Test Case3-Login User with correct email and password")
	public void inValidLogin() {
		assertEquals(
				homePage.verifyHomePageIsVisible().clickOnLogin().inValidLogin("Automationmail123@xyz.com", "Password"),
				"Your email or password is incorrect!");
	}
	@Test(description = "Test Case4-Logout User")
	public void loginThenLogOut() {
		assertEquals(homePage.verifyHomePageIsVisible().clickOnLogin().login("Automationmail1234@xyz.com", "Password")
			.verifyLoggedInUserIsDisplayed().logOut(),"https://automationexercise.com/login");

	}

}
