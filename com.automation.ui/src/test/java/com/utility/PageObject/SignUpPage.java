package com.utility.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ui.models.SignUpBuilder;
import com.utility.ui.BrowserUtility;

public class SignUpPage extends BrowserUtility {
	
	private static final By TITLE_MR_RADIOBUTTON_LOCATOR = By.id("id_gender1") ;
	private static final By TITLE_MRs_RADIOBUITTON_LOCATOR = By.id("id_gender2") ;
	private static final By NAME_TEXTBOX_LOCATOR = By.id("name") ;
	private static final By PASSWORD_TEXTBOX_LOCATOR = By.id("password") ;
	private static final By DOB_DAY_DROPDOWN_LOCATOR = By.id("days");
	private static final By DOB_MONTH_DROPDOWN_LOCATOR = By.id("months") ;
	private static final By DOB_YEAR_DROPDOWN_LOCATOR = By.id("years") ;
	private static final By SIGNUP_NEWSLETTER_CHECKBOX_LOCATOR = By.id("newsletter");
	private static final By RECEIVE_SPECIAL_OFFER_CHECKBOX_LOCATOR = By.id("optin");
	private static final By FIRSTNAME_TEXTBOX_LOCATOR = By.id("first_name");	
	private static final By LASTNAME_TEXTBOX_LOCATOR = By.id("last_name");
	private static final By ADDRESS_TEXTBOX_LOCATOR = By.id("address1");
	private static final By COUNTRY_DROPDOWN_LOCATOR = By.id("country");
	private static final By ZIPCODE_TEXTBOX_LOCATOR = By.id("zipcode");
	private static final By MOBILE_NUMBER_CHECKBOX_LOCATOR = By.id("mobile_number");
	private static final By CREATE_ACCOUNT_BUTTON_LOCATOR = By.xpath("//button[text()='Create Account']");
	private static final By STATE_TEXTBOX_LOCATOR = By.id("state");
	private static final By CITY_TEXTBOX_LOCATOR = By.id("city");
	
	
	
	public SignUpPage(WebDriver driver) {
		super(driver);
	}

	public AccountCreatedPage createAccount(SignUpBuilder signUpBuilder) {
		if(signUpBuilder.getGender() == "MR") {
		clickOn(TITLE_MRs_RADIOBUITTON_LOCATOR);
		}else {
			clickOn(TITLE_MR_RADIOBUTTON_LOCATOR);
		}
		enterText(NAME_TEXTBOX_LOCATOR, signUpBuilder.getName());
		enterText(PASSWORD_TEXTBOX_LOCATOR,signUpBuilder.getPassword());
		//String birthDate[] =dateOfBirth.split("/");
		//selectValueFromDropDown(DOB_DAY_DROPDOWN_LOCATOR, birthDate[0]);
		//selectValueFromDropDown(DOB_MONTH_DROPDOWN_LOCATOR, birthDate[1]);
		//selectValueFromDropDown(DOB_YEAR_DROPDOWN_LOCATOR, birthDate[2]);
		clickOn(SIGNUP_NEWSLETTER_CHECKBOX_LOCATOR);
		clickOn(RECEIVE_SPECIAL_OFFER_CHECKBOX_LOCATOR);
		enterText(FIRSTNAME_TEXTBOX_LOCATOR, signUpBuilder.getFirstName());
		enterText(LASTNAME_TEXTBOX_LOCATOR, signUpBuilder.getLastName());
		enterText(ADDRESS_TEXTBOX_LOCATOR, signUpBuilder.getAddress());
		//selectValueFromDropDown(COUNTRY_DROPDOWN_LOCATOR, signUpBuilder.getCoun);
		enterText(STATE_TEXTBOX_LOCATOR, signUpBuilder.getState());
		enterText(CITY_TEXTBOX_LOCATOR, signUpBuilder.getCity());
		enterText(ZIPCODE_TEXTBOX_LOCATOR, signUpBuilder.getZipcode());
		enterText(MOBILE_NUMBER_CHECKBOX_LOCATOR, signUpBuilder.getMobileNumber());
		clickOn(CREATE_ACCOUNT_BUTTON_LOCATOR);
		return new AccountCreatedPage(getDriver());
		
	}
	
}
