package DDT;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.Data.Path;
import com.crm.FileUtility.ReadFromExcel;

public class SameButDifferent {
	@DataProvider (name = "dwsLogin")
	public Object[] [] sender() throws EncryptedDocumentException, IOException {
//		Object[] [] obj = new Object[3][2] ;
//		obj[0][0] = "admin01@gmail.com" ;
//		obj[0][1] = "admin01 " ;
//		obj[1][0] = "admin02@gmail.com" ;
//		obj[1][1] = "admin02" ;
//		obj[2][0] = "admin03@gmail.com" ;
//		obj[2][1] = "admin03" ;
		
		String[][] obj = ReadFromExcel.multipleData(Path.getDwsLogin(), "Login") ;
		return obj;
	}
	
	@Test(dataProvider ="dwsLogin") 
	public void receiver(String username , String password) {
//		WebDriver driver = new ChromeDriver() ;
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)) ;
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.findElement(By.className("ico-login")).click();
//		driver.findElement(By.id("Email")).sendKeys(username) ;
//		driver.findElement(By.id("Password")).sendKeys(password) ;
//		driver .close() ;
		
		System.out.println(username);
		System.out.println(password);
		WebDriver driver = new ChromeDriver() ;
	}

}
