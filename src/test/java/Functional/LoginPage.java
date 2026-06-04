package Functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginPage {
	@Test(priority = 0,groups = "Integration")
	public void tc_005() {
		System.out.println("Iam tc_005");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.nike.in/");
		driver.close();
	}
	@Test(priority = 1,groups = "Integration")
	public void tc_006() {
		System.out.println("Iam tc_006");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.easemytrip.com/");
		driver.close();
	}
}