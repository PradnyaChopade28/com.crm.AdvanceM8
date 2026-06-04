package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class RemoveTheHighestPriceProduct extends Base{
@Test	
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
}