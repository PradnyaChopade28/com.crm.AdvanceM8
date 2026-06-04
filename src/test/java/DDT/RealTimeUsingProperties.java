package DDT;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.crm.FileUtility.ReadFromProperties;

public class RealTimeUsingProperties {
	public static WebDriver driver = null ;
	public static void main(String[] args) throws IOException {
		String browser = ReadFromProperties.singleData("browser") ;
		String url = ReadFromProperties.singleData("url") ;
		String username = ReadFromProperties.singleData("username") ;
		String password = ReadFromProperties.singleData("password") ;
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver() ;
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver() ;
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver() ;
		}
		else {
			driver = new ChromeDriver() ;
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
	}
}

