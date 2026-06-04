package System;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Leave {
	@Test(priority = 0,groups = "Functional")
	public void tc_007() {
		System.out.println("Iam tc_007");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.com/");
		driver.close();
		fail();
	}
	@Test(priority = 1,groups = "Functional")
	public void tc_008() {
		System.out.println("Iam tc_008");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.swiggy.com/");
		driver.close();
		fail();
	}
}