package com.crm.JavaUtility;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShot {
	public static String dynamicNameWithDateAndTime(String name) {
		String dynamic = LocalDateTime.now().toString().replaceAll(":", "-") ;
		String fileName = name+dynamic ;
		return fileName;
	}
	public static void takeWebpageScreenshot(WebDriver driver, String path) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver ;
		File from = ts.getScreenshotAs(OutputType.FILE) ;
		File to = new File(path) ;
		FileHandler.copy(from, to);
	
	}

}
