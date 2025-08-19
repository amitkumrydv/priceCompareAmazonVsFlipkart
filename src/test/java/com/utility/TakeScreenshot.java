package com.utility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class TakeScreenshot {
	
	
	
	public void takeScreenShotCaptaElement(WebElement captchaelement, WebElement inputField ) throws IOException, TesseractException, InterruptedException {
	
		AllTypeWait wait = new AllTypeWait();
		
		System.out.println(" Start takeScreenShotCaptaElement() ");

	
		

		wait.waitUntilElementVisible(captchaelement);
	// take screenshot for specific element 
	File takeScreenShots = captchaelement.getScreenshotAs(OutputType.FILE);

	// Create file location
	File target = new File(System.getProperty("user.dir") + "/ScreenShots/" + "shot.png");

	// Insert the file on the location
	FileUtils.copyFile(takeScreenShots, target);
	
	
	
   // It use for the image reading in text format
	Tesseract tesseract = new Tesseract();

	
	tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");

	// tesseract.setDatapath(System.getProperty("D:\\Sowftware\\TesserApp\\tesseract-ocr-tesseract-e3f272b\\tessdata"));

	Thread.sleep(5000);
	
	// store the text in string variable
	String textCapture = tesseract.doOCR(target);

	System.out.println(" textCapture   --> " + textCapture);



	inputField.clear();
	inputField.click();
	Thread.sleep(5000);
	
	
  // I am using a loop to enter characters slowly because the CAPTCHA does not accept fast input.
	for (char captuaChar : textCapture.toCharArray()) {

		inputField.sendKeys(Character.toString(captuaChar));
		Thread.sleep(3000);

	}
	
	}
	
	

}
