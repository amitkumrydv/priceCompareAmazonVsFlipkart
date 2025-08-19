package com.testCase;

import java.io.IOException;
import java.io.Serializable;

import org.testng.annotations.Test;

import com.BaseClass.BaseClass;
import com.pageObject.AmazonPageObject;
import com.pageObjectMethod.HandleElementsPageObjectMethod;

import net.sourceforge.tess4j.TesseractException;

public class PriceComparisionTestCase extends BaseClass implements Serializable{
	
	

	
	HandleElementsPageObjectMethod handleElementsPageObjectMethod;


	
	@Test
	public void comparePricesBetweenAmazonAndFlipkart() throws IOException, TesseractException, InterruptedException {
		
		AmazonPageObject amazonPageObject = new AmazonPageObject(driver);
		
		String captchataitle = amazonPageObject.captchaPageTitle();
		
		
		System.out.println(" captchataitle "+captchataitle);
		
		String title = "Amazon.com";
			
		while (title.equalsIgnoreCase(captchataitle)) {

			System.out.println(" Captcha page title " + driver.getTitle());
			
			amazonPageObject.captureCaptcha();
			amazonPageObject.clickOnSubmit();
			
			
			System.out.println("Captcha title "+amazonPageObject.captchaPageTitle());
			
		}
			amazonPageObject.changeTheLanguage();
			amazonPageObject.searchProduct();

		
		
		
	}
	
	
	

}
