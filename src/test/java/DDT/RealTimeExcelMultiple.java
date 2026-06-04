package DDT;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.Data.Path;
import com.crm.FileUtility.ReadFromExcel;

public class RealTimeExcelMultiple {
	@Test
	public void main1() throws EncryptedDocumentException, IOException {
		String[] [] str = ReadFromExcel.multipleData(Path.getDwsLogin(), "Login") ;
		
		
	}

}
