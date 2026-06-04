//package Functional;
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.Parameters;
//import org.testng.annotations.Test;
//
//import com.beust.jcommander.Parameter;
//
//public class Admin {
//@Parameters("url")	
//@Test(priority = 0,groups = "Smoke")
//public void tc_001(String url) {
//	System.out.println("Iam tc_001");
//	WebDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//	driver.get(url);
//	driver.close();
//}
//@Parameters("url")
//@Test(priority = 1,groups = "Smoke")
//public void tc_002(String url) {
//	System.out.println("Iam tc_002");
//	WebDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//	driver.get(url);
//	driver.close();
//}
//}




package Functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class Admin {	
WebDriver driver = null ;
@Test(priority = 0,groups = "Smoke")
public void tc_001(String url) {
	Reporter.log("Iam tc_001", true);
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	driver.close();
}

@Test(priority = 1,groups = "Smoke")
public void tc_002() {
	Reporter.log("Iam tc_002", true);
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	driver.close();
}
}