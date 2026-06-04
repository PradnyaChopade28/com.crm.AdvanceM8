package DDT;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import com.crm.Data.Path;
import com.crm.FileUtility.ReadFromExcel;

public class RealTimeExcel {
	public void main1() throws EncryptedDocumentException, IOException {
		String username1 = ReadFromExcel.singleData(Path.getDwsLogin(), "sheet1", 0, 0) ;
		System.out.println(username1);
		String password1 = ReadFromExcel.singleData(Path.getDwsLogin(), "sheet1", 0, 1);
		System.out.println(password1);
		String username2 = ReadFromExcel.singleData(Path.getDwsLogin(), "sheet1", 1, 0);
		System.out.println(username2);
		String password2 = ReadFromExcel.singleData(Path.getDwsLogin(), "sheet1", 1, 1);
		System.out.println(password2);
		
	}

}
