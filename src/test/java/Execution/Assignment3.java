package Execution;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class Assignment3 extends Base{
	@Test(priority = 0,groups = "smoke")
	public void accountOnTwitter() throws Exception {
		String expected_Url = "https://demowebshop.tricentis.com/news/rss/1";
		String twitter = "https://x.com/nopCommerce";
		String parent = "https://demowebshop.tricentis.com/";
		
//		Scroll down to the List
		Actions act = new Actions(driver);
		WebElement element = driver.findElement(By.linkText("Facebook"));
		act.scrollToElement(element).perform();
		
//		click on links one by one
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		for(WebElement link : links) {
			String actual_Url = driver.getCurrentUrl();
			if(expected_Url.equals(actual_Url)) {
			    driver.navigate().back();
			}
			link.click();
			driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
			Thread.sleep(2000);
		}
//		get window handles and switch controller on twitter
		Set<String> handles = driver.getWindowHandles();
		for(String handle : handles) {
		    driver.switchTo().window(handle);
		    String child = driver.getCurrentUrl();
		    
//		   varify creataccount button
		    if(child.equals(twitter)) {
		    	driver.findElement(By.xpath("//button[@aria-label='Back']")).click();
				WebElement creatAccount = driver.findElement(By.xpath("//span[text()='Create account']"));
				if(creatAccount.isEnabled()) {
					creatAccount.click();
//					perform actions on twitter
					driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Sampada");
					driver.findElement(By.xpath("//input[@name='email']")).sendKeys("sampada173@gmail.com");
					WebElement month = driver.findElement(By.id("SELECTOR_1"));
					Select selMonth = new Select(month);
					selMonth.selectByVisibleText("May");
					
					WebElement day = driver.findElement(By.id("SELECTOR_2"));
					Select selDay = new Select(day);
					selDay.selectByValue("14");
					
					WebElement year = driver.findElement(By.id("SELECTOR_3"));
					Select selYear = new Select(year);
					selYear.selectByVisibleText("2001");
					
				}
				else {
					driver.close();
					throw new Exception("Button is not enabled in twitter.");
				}
		    }
		}
		Set<String> windows = driver.getWindowHandles();
		for(String window : windows) {
			driver.switchTo().window(window);
			String current = driver.getCurrentUrl();
			if(current.equals(parent)) {
				driver.findElement(By.className("ico-logout")).click();
				driver.close();
			}
		}
			
	}
	@Test(priority = 1,groups = "smoke")
	public void youtube() throws InterruptedException, IOException {
		String youtube = "https://www.youtube.com/user/nopCommerce";
		String expected_Url = "https://demowebshop.tricentis.com/news/rss/1";
		String parent = "https://demowebshop.tricentis.com/";
		
//		Scroll down to the List
		Actions act = new Actions(driver);
		WebElement element = driver.findElement(By.linkText("Facebook"));
		act.scrollToElement(element).perform();
		
//		click on links one by one
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		for(WebElement link : links) {
			String actual_Url = driver.getCurrentUrl();
			if(expected_Url.equals(actual_Url)) {
			    driver.navigate().back();
			}
			link.click();
			driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
			Thread.sleep(2000);
		}
		
		Set<String> handles = driver.getWindowHandles();
		for(String handle : handles) {
			driver.switchTo().window(handle);
			String actual_Url = driver.getCurrentUrl();
			if(youtube.equals(actual_Url)) {
				TakesScreenshot ts = (TakesScreenshot)driver;
				File from = ts.getScreenshotAs(OutputType.FILE);
				File to = new File("E:\\Eclipse IDE\\.metadata\\Automation\\com.crm.AdvanceM8\\src\\test\\resources\\ScreenShot\\youtube"
						+ ".png");
				FileHandler.copy(from, to);
			}
			
		}
	}
}