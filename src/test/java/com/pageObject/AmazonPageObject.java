package com.pageObject;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.BaseClass;
import com.utility.ActionPerform;
import com.utility.AllTypeWait;
import com.utility.TakeScreenshot;

import net.sourceforge.tess4j.TesseractException;

public class AmazonPageObject  {

	 WebDriver driver;

	public AmazonPageObject(WebDriver ldriver) {
		
	this.driver=ldriver;

		// It is initialize for the @FindBy annotation
		PageFactory.initElements(ldriver, this);
	}

	// If getting captch
	@FindBy(xpath = "//img[contains(@src,'https://images-na')]")
	@CacheLookup
	WebElement captureCaptua;

	@FindBy(id = "captchacharacters")
	@CacheLookup
	WebElement inputField;

	@FindBy(xpath = "//button[@type='submit']")
	@CacheLookup
	WebElement submit;

	// change the language

	@FindBy(xpath = "//div[@id='nav-tools']//a[@id='icp-nav-flyout' or contains(@href, '/customer-preferences/')]")
	@CacheLookup
	WebElement language;

	@FindBy(xpath = "//div[@id='nav-flyout-icp']//a[contains(@class,'icp-flyout-change')][normalize-space()='Change']")
	@CacheLookup
	WebElement changeLanguage;

	@FindBy(xpath = "//a[@id='icp-currency-dropdown_53']")
	@CacheLookup
	WebElement dropDownLanguage;

	@FindBy(xpath = "//a[@id='icp-currency-dropdown_44']//span[@dir='ltr'][contains(text(),'-')]")
	@CacheLookup
	WebElement selectLanguage;

	@FindBy(xpath = "//input[@type='submit' or @id='nav-search-submit-button']")
	@CacheLookup
	WebElement saveChanges;

	// Search the product

	@FindBy(id = "twotabsearchtextbox")
	@CacheLookup
	WebElement search;

	@FindBy(id = "nav-search-submit-button")
	@CacheLookup
	WebElement clickSearch;

	// Creat all require object
	TakeScreenshot takescreenshot = new TakeScreenshot();

	ActionPerform actionPerform;

	AllTypeWait wait;

	// take the screenshots of captcha and enter the input
	public void captureCaptcha() throws IOException, TesseractException, InterruptedException {
		
System.out.println(" Started captureCaptcha()");
		takescreenshot.takeScreenShotCaptaElement(captureCaptua, inputField);

	}

	public String captchaPageTitle() {

		String title = driver.getTitle();

		System.out.println("title  " + title);

		return title;
	}

	// After run above method successful
	public void clickOnSubmit() {

		submit.click();
	}

	// Change the language is static
	public void changeTheLanguage() {
		
		AllTypeWait wait = new AllTypeWait();
		
		wait.waitUntilElementVisible(language);

		actionPerform.mouseMoveOnElement(language);

		changeLanguage.click();

		dropDownLanguage.click();

		Select select = new Select(selectLanguage);

		select.selectByVisibleText("INR");

		saveChanges.click();

	}

	// Search the product on nav-barch in search input
	public void searchProduct() {

		wait.waitUntilElementVisible(search);

		search.clear();
		search.click();
		System.out.println("Search ");
		search.sendKeys("iphone XR (64GB)- Yellow");

		clickSearch.click();

	}

}
