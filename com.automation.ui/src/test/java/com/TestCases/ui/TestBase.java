package com.TestCases.ui;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.Enum.Browser;
import com.utility.PageObject.HomePage;

public class TestBase {
	HomePage homePage;
	
	@BeforeMethod
	public void setUp() {
		homePage = new HomePage(Browser.CHROME);
		homePage.getDriver().get("https://automationexercise.com");
	}
	@AfterMethod
	public void tearDown() {
		homePage.getDriver().quit();
	}

}
