

package com.utility.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.ui.BrowserUtility;

public class AccountCreatedPage extends BrowserUtility {
	private static final By ACCOUNT_CREATED_MESSAGE_LOCATOR = By.xpath("//b[text()='Account Created!']");
	private static final By CONTINUE_BUTTON_LOCATOR = By.xpath("//a[@class=\'btn btn-primary\']");
	
	public AccountCreatedPage(WebDriver driver) {
		super(driver);
	
	}

	
	public HomePage verifyAccountCreatedandClickContinueButton() {
		if(checkWebElementDisplayed(ACCOUNT_CREATED_MESSAGE_LOCATOR)) {
			clickOn(CONTINUE_BUTTON_LOCATOR);
			return new HomePage(getDriver());
			}else {
				throw new AssertionError("Account Creation Message missing");
			}
		
		
	}

}
