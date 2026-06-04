package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class AddToCart extends Base {
    @Test
    public void addToCart() throws InterruptedException {
        // Scroll Down
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,700)");
        Thread.sleep(2000);

        // Click 25$ Gift Card
        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
        Thread.sleep(2000);

        // Fill Details
        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Anisha");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("anisha@gmail.com");
        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Pradnya");
        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("pradnya@gmail.com");
        driver.findElement(By.id("giftcard_2_Message")).sendKeys("Best Wishes");
        Thread.sleep(2000);

        // Change Quantity
        WebElement quantity = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
        quantity.clear();
        quantity.sendKeys("2");
        Thread.sleep(2000);

        // Add To Cart
        driver.findElement(By.id("add-to-cart-button-2")).click();
        Thread.sleep(2000);

        // Open Shopping Cart
        driver.findElement(By.linkText("Shopping cart")).click();
        Thread.sleep(2000);

        // Verification
        List<WebElement> product = driver.findElements(By.xpath("//a[text()='$25 Virtual Gift Card']"));
        if(product.size() > 0) {
            System.out.println("25$ Gift Card added successfully");
        }
        else {
            System.out.println("Gift Card not added");
        }
    }
}