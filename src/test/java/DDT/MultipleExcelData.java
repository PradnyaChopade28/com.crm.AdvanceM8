package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleExcelData {
	
	public void main() throws EncryptedDocumentException , IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\pradn\\Downloads\\Selenium\\DwsLogin.xlsx") ;
		Workbook wb = WorkbookFactory.create(fis) ;
		Sheet sh = wb.getSheet("Login") ;
		int row = sh.getRow(0).getPhysicalNumberOfCells();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("row :"+row);
		System.out.println("Column :"+column);
		String[] [] str = new String[row] [column] ;
		for(int i = 0 ; i<row ; i++) {
			for (int j = 0; j< column; j++) {
				str[i] [j] =sh.getRow(i).getCell(j).toString() ;
			}
		}
		System.out.println(str[1][0]);
		System.out.println(str[1][1]);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(str[1][0]) ;
		driver.findElement(By.id("Password")).sendKeys(str[1][1]) ;
		
		
	
	}

}
