package com.utility.ui;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Enum.Browser;

import static com.Enum.Browser.*;

public abstract class BrowserUtility {
	private WebDriver driver;
	private WebDriverWait wait;
	private Select select;

	public BrowserUtility(WebDriver driver) {
		super();
		this.setDriver(driver);

	}
	public BrowserUtility(Browser browser) {
		super();
		if(browser.equals(CHROME)) {
			driver = new ChromeDriver();
		}else if(browser.equals(EDGE)) {
			driver = new EdgeDriver();
		}else {
			driver = new FirefoxDriver();
			}


	}
	
	
	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	public void clickOn(By locator) {
		wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		

	}

	public void enterText(By locator, String testToEnter) {
		wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(testToEnter);
	}

	public boolean checkWebElementDisplayed(By locator) {
		wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
	}
	public void selectValueFromDropDown(By locator,String textValueToBeSelected) {
		wait = new WebDriverWait(getDriver(),Duration.ofSeconds(10));
		WebElement dropDown = wait.until(ExpectedConditions.elementToBeClickable(locator));
		select = new Select(dropDown);
		select.selectByVisibleText(textValueToBeSelected);
		
		
	}
	public String getLocatorText(By locator) {
		wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
		WebElement textElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		return textElement.getText();
	}
	public String getPageUrl() {
		return getDriver().getCurrentUrl();
	}

	
	

}
