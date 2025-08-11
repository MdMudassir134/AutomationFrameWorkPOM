package com.utility.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Enum.Browser;
import com.utility.ui.BrowserUtility;

public final class HomePage extends BrowserUtility {

	private static final By AUTOMATION_EXERCISE_LOGO_LOCATOR = By.xpath("//img[@src='/static/images/home/logo.png']");
	private static final By LOGIN_SIGNUP_BUTTON_LOCATOR = By.xpath("//a[@href='/login']");
	private static final By LOGGED_IN_USER_LOCATOR = By.xpath("//i[@class='fa fa-user']//following-sibling::b");
	private static final By LOGOUT_BUTTON_LOCATOR = By.xpath("//a[@href='/logout']");

	public HomePage(WebDriver driver) {
		super(driver);
		driver.get("https://automationexercise.com/");
	}

	public HomePage(Browser chrome) {
		super(chrome);

	}

	public HomePage verifyHomePageIsVisible() {
		if (checkWebElementDisplayed(AUTOMATION_EXERCISE_LOGO_LOCATOR)) {
			return this;
		} else {
			throw new AssertionError("HomePage Loding issue");
		}
	}

	public LoginPage clickOnLogin() {
		clickOn(LOGIN_SIGNUP_BUTTON_LOCATOR);
		return new LoginPage(getDriver());

	}

	public String getCurrentLoginUser() {
		return getLocatorText(LOGGED_IN_USER_LOCATOR);

	}

	public HomePage verifyLoggedInUserIsDisplayed() {
		if (checkWebElementDisplayed(LOGGED_IN_USER_LOCATOR)) {
			return this;
		} else {
			throw new AssertionError("Logged in user is not displayed");
		}

	}
	public String logOut() {
		clickOn(LOGOUT_BUTTON_LOCATOR);
		return getPageUrl();
		
	}

}
