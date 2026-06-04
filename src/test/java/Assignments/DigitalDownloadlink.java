package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class DigitalDownloadlink extends Base{
@Test
public void digitalDownloadlink() throws Exception {
	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	
	WebElement sortBy = driver.findElement(By.id("products-orderby"));
	if(sortBy.isEnabled()) {
		sortBy.click();
		System.out.println("SortBy is enabled");
		List<WebElement> options = driver.findElements(By.xpath("//select[@id='products-orderby']/option"));
		for(WebElement option : options) {
			option.click();
			
		}
	}
	else {
		driver.close();
		throw new Exception("SortBy is disabled");
	}
	
	WebElement viewAs = driver.findElement(By.id("products-viewmode"));
	if(viewAs.isEnabled()) {
		viewAs.click();
		List<WebElement> options = driver.findElements(By.xpath("//select[@id='products-viewmode']/option"));
		for(WebElement option :options) {
			option.click();
		}
	}
	else {
		driver.close();
		throw new Exception("viewAs is disabled");
	}
	
	WebElement display = driver.findElement(By.id("products-pagesize"));
	if(viewAs.isEnabled()) {
		display.click();
		List<WebElement> options = driver.findElements(By.xpath("//select[@id='products-pagesize']/option"));
		for(WebElement option :options) {
			option.click();
		}
	}
	else {
		driver.close();
		throw new Exception("display is disabled");
	}
}
}