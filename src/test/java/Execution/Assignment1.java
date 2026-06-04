package Execution;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class Assignment1 extends Base{
	@Test(priority = 0,groups = "Functional")
	public void addToCart() throws InterruptedException {
//		add 25$ giftcard product to the shopping cart
		driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
		Thread.sleep(2000);
		
//		fill all the details of shopping cart
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Anisha");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("anisha@gmail.com");
		Thread.sleep(2000);
		
//		change the quantity to 2
		WebElement quantity= driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		quantity.clear();
		quantity.sendKeys("2");
		
//		add the product to shopping cart
		driver.findElement(By.id("add-to-cart-button-2")).click();
		
//		Verify the 25$ gift cart
		List<WebElement> products = driver.findElements(By.className("product-name"));
		for(WebElement product : products) {
			String text = product.getText();
			if(text.equals("$25 Virtual Gift Card")) {
				System.out.println(" 25$ gift cart is added successfully in shopping cart.");
			}
			else {
				System.out.println(" 25$ gift cart is not added successfully in shopping cart.");
			}
		}
	}
	
	@Test(priority = 1,groups = "Functional")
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
			String expected_Data = "Sampada";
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