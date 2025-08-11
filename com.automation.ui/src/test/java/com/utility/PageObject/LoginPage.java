package com.utility.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.ui.BrowserUtility;

public class LoginPage extends BrowserUtility {

	private static final By NEW_USER_SIGNUP_SECTION_LOCATOR = By.xpath("//div[@class='signup-form']");
	private static final By SIGNUP_USER_NAME_TEXTBOX_LOCATOR = By.xpath("//input[@data-qa='signup-name']");
	private static final By SIGNUP_EMAIL_TEXTBOX_LOCATOR = By.xpath("//input[@data-qa='signup-email']");
	private static final By SIGNUP_BUTON_LOCATOR = By.xpath("//button[text()='Signup']");
	private static final By SIGNIN_EMAIL_TEXT_BOX_LOCATOR = By.xpath("//input[@data-qa='login-email']");
	private static final By SIGNIN_PASSWORD_TEXT_BOX_LOCATOR = By.xpath("//input[@data-qa='login-password']");
	private static final By SIGIN_BUTON_LOCATOR = By.xpath("//button[text()='Login']");
	private static final By INCORRECT_EMAIL_PASSWORD_MESSAGE_LOCATOR = By.xpath("//p[text()='Your email or password is incorrect!']");

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	public LoginPage verifyNewUserSignUpVisible() {
		if (checkWebElementDisplayed(NEW_USER_SIGNUP_SECTION_LOCATOR)) {

			return this;
		} else {
			throw new AssertionError("Login Page not loaded");
		}

	}

	public SignUpPage signup(String userName, String email) {
		enterText(SIGNUP_USER_NAME_TEXTBOX_LOCATOR, userName);
		enterText(SIGNUP_EMAIL_TEXTBOX_LOCATOR, email);
		clickOn(SIGNUP_BUTON_LOCATOR);
		return new SignUpPage(getDriver());

	}

	public HomePage login(String email, String password) {
		enterText(SIGNIN_EMAIL_TEXT_BOX_LOCATOR, email);
		enterText(SIGNIN_PASSWORD_TEXT_BOX_LOCATOR, password);
		clickOn(SIGIN_BUTON_LOCATOR);
		return new HomePage(getDriver());

	}
	public String inValidLogin(String email,String password) {
		enterText(SIGNIN_EMAIL_TEXT_BOX_LOCATOR, email);
		enterText(SIGNIN_PASSWORD_TEXT_BOX_LOCATOR, password);
		clickOn(SIGIN_BUTON_LOCATOR);
		return getLocatorText(INCORRECT_EMAIL_PASSWORD_MESSAGE_LOCATOR);
		
		
		
	}

}
