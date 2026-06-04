package PageObjectRepository;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.POM.HomePage;

import com.crm.FileUtility.ReadFromProperties ;

public class Sample {
	public static WebDriver driver = null ;
	@Test
	public void main() throws IOException {
		String browser = ReadFromProperties.singleData("browser");
		String url = ReadFromProperties.singleData("url");
		String username = ReadFromProperties.singleData("username");
		String password = ReadFromProperties.singleData("password");
		
		if(browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("FireFox")) {
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		
		HomePage home = new HomePage(driver);
		home.getLoginLink().click();
		home.getEmail().sendKeys(username);
		home.getPassword().sendKeys(password);
		home.getLoginbutton().click();
		home.getBooks().click();
}	
}