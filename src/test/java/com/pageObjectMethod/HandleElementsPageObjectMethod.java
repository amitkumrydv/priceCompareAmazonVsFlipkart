package com.pageObjectMethod;

import com.BaseClass.BaseClass;

public class HandleElementsPageObjectMethod extends BaseClass {
	
	
	
	public String captchaPageTitle() {
		
		
		String title =driver.getTitle();
		
		System.out.println("title  " +title);
		
		return title;
	}
	

}
