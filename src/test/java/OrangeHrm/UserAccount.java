package OrangeHrm;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class UserAccount {
@Test
public void main() throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	driver.findElement(By.linkText("Admin")).click();
	driver.findElement(By.cssSelector(".oxd-icon.bi-plus.oxd-button-icon")).click();
	
    driver.findElement(By.className("oxd-select-text-input")).click();
    Actions act1 = new Actions(driver);
    act1.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
    
    driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
    Actions act2 = new Actions(driver);
    act2.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
    
    WebElement employeeName = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
    employeeName.sendKeys("p");
	Thread.sleep(5000);
	Actions act3 = new Actions(driver);
	act2.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	
	Random r = new Random();
	int num = r.nextInt(10000);
	String name = "Sam"+num ;
	System.out.println(name);
	driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(name);
	
	driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Sam@1234");
	
	driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Sam@1234");
	
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	List<WebElement> list = driver.findElements(By.xpath("//div[@class='data']"));
	for(WebElement ele : list) {
		String text = ele.getText();
	    if(text.equals(name)) {
	    	System.out.println("User is added successfully.");
	    }
	}
	driver.close();
	
}
}