package com.utility;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.BaseClass;

public class AllTypeWait  extends BaseClass{
	
	
	
	public void waitUntilElementVisible(WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // Explicit wait for specific // conditions
		wait.until(ExpectedConditions.visibilityOf(element));
		
		
	}
	

}
