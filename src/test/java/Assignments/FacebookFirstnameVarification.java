package Assignments;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class FacebookFirstnameVarification extends Base{
@Test
public void facebook() throws Exception {
	String expected_Url = "https://demowebshop.tricentis.com/news/rss/1";
	String facebook = "https://www.facebook.com/nopCommerce";
	
	Actions act = new Actions(driver);
	WebElement element = driver.findElement(By.linkText("Facebook"));
	act.scrollToElement(element).perform();
	Thread.sleep(1000);
	
    String parent = driver.getWindowHandle();
	
	List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
	for(WebElement ele : links) {
		String actual_Url = driver.getCurrentUrl();
		if(expected_Url.equals(actual_Url)) {
			driver.navigate().back();
		}
		ele.click();
		driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		Thread.sleep(1000);
	}
	Thread.sleep(2000);
	Set<String> child = driver.getWindowHandles();
	for(String childPage : child) {
		if(!childPage.equals(parent)) {
	        driver.switchTo().window(childPage);

	        String url = driver.getCurrentUrl();

		if(url.equals(facebook)) {
			driver.findElement(By.xpath("//div[@class='x1rg5ohu']")).click();
		}
		
		String expected = "https://www.facebook.com/reg/?entry_point=logged_out_dialog&next=%2FnopCommerce";
		String expected_Data = "Pradnya";
		Set<String> handles = driver.getWindowHandles();
		for(String handle : handles ) {
			String actual = driver.getCurrentUrl();
			if(expected.equals(actual)) {
				driver.switchTo().window(handle);
				WebElement firstName = driver.findElement(By.linkText("First name"));
				firstName.sendKeys(expected_Data);
				String actual_Data = firstName.getAttribute("value");
				if(expected_Data.equals(actual_Data)) {
					System.out.println("Name is Successfully passed");
				}
				else {
					System.out.println("Name is not Successfully passed");
				}
			}
		}
	}
	}
    driver.switchTo().window(parent);
       
}
}