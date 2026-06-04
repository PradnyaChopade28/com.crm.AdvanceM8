package TestScripts;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class UsingConfiguration extends Base {
	
	@Test
	public void tc_001() {
		driver.findElement(By.id("small-searchterms")).sendKeys("configure") ;
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		System.out.println("tc_001");
		
	}

}
