package com.TestCases.ui;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.Enum.Browser;
import com.ui.models.SignUpBuilder;
import com.utility.PageObject.HomePage;
import com.utility.PageObject.LoginPage;

public class RegistrationTest extends TestBase {

	@Test(description = "Test CASE1- Register User")
	public void registerUser() {
		SignUpBuilder signUpBuilder = new SignUpBuilder.Builder().name("Mohammed").password("Password").gender("MR").firstName("Mohammed").lastName("Uddin").address("Hyderabad").state("Telangana").city("Hyderabad").zipcode("500070").mobileNumber("999999987").build();
		assertEquals(homePage.verifyHomePageIsVisible().clickOnLogin().verifyNewUserSignUpVisible()
				.signup("Mohammed", "mohammed1a2b4h6f8@gmial.com")
				.createAccount(signUpBuilder)
				.verifyAccountCreatedandClickContinueButton().getCurrentLoginUser(), "MohammedMohammed");

	}

}
