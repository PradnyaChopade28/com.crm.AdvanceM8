package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HardAssertMethods {
	public static WebDriver driver = null ;
	@BeforeMethod
	public void pre() {
		assertNull(driver, "driver does not contains null");
		driver = new ChromeDriver() ;
		assertNotNull(driver, "deriver contains null data");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)) ;
		driver.get("https://demowebshop.tricentis.com") ;
		System.out.println("BeforeMethod");
	}
	
	@Test
	public void main() {
		String expected_url = "https://demowebshop.tricentis.com" ;
		String actual_url= driver.getCurrentUrl();
		assertEquals(actual_url, expected_url, "I am not in DWS Page");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("pradnyachopade12@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Sanu123@");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		String actual_url2 = driver.getCurrentUrl() ;
		assertNotEquals(actual_url2, expected_url,"Defect is found");
		WebElement forgotPassword = driver.findElement(By.className("forgot-password")) ;
		assertTrue(forgotPassword.isDisplayed(), "forgot password element is not displayed.") ;
		WebElement email = driver.findElement(By.id("Email")) ;
		String textValue = email.getAttribute("value") ;
		assertFalse(("".equals(textValue))) ;
		
	}
	@AfterMethod
	public void post() {
		driver.close();
		System.out.println("AfterMethod");
	}

}
