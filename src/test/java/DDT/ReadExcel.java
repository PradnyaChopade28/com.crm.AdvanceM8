package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadExcel {
@Test
public void main() throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("C:\\Users\\pradn\\Downloads\\Selenium\\DwsLogin.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	String username1 = sh.getRow(0).getCell(0).toString();
	System.out.println(username1);
	String password1 = sh.getRow(0).getCell(1).toString();
	System.out.println(password1);
	System.out.println("___________________________________________");
	
	String username2 = sh.getRow(1).getCell(0).toString();
	System.out.println(username2);
	String password2 = sh.getRow(1).getCell(1).toString();
	System.out.println(password2);
}
}