package com.utility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.BaseClass.BaseClass;

public class ActionPerform extends BaseClass {


	Actions action = new Actions(driver);

	public void mouseMoveOnElement(WebElement element) {

		action.moveToElement(element).perform();
	}

}
