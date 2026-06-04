package Execution;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class Assignment2 extends Base{
	@Test(priority = 0,groups = "system")	
	public void removeHighestPriceProduct() throws InterruptedException {
		driver.findElement(By.linkText("Digital downloads")).click();

		//Add to Cart
		List<WebElement> addToCart = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for(WebElement ele : addToCart) {
			ele.click();
			Thread.sleep(1000);
		}
	    driver.findElement(By.xpath("//span[@class='cart-label']")).click();
	    
	    //find highest price product
		List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		double max = 0 ;
		int index = 0 ;
		for(int i =0 ;i<prices.size(); i++) {
			String text = prices.get(i).getText();
			double price = Double.parseDouble(text);
			
			if(price>max) {
				max = price ;
				index = i ;
			}
		}
		System.out.println("Highest Price = " + max);

	    // Remove highest price product
	    List<WebElement> removeCheckbox =
	            driver.findElements(By.name("removefromcart"));

	    removeCheckbox.get(index).click();

	    // Update cart
	    driver.findElement(By.name("updatecart")).click();

	    System.out.println("Highest price product removed");

	}
	@Test(priority = 1,groups = "system")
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