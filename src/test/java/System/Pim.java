package System;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Pim {
	@Test(priority = 0,groups = "Regrretion")
	public void tc_009() {
		System.out.println("Iam tc_009");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.royalenfield.com/");
		driver.close();
	}
	@Test(priority = 1,groups = "Regrretion")
	public void tc_0010() {
		System.out.println("Iam tc_0010");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://global.toyota/en/");
		driver.close();
	}
}