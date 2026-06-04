package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {
	public static String singleData(String path, String sheet , int row , int column) throws IOException {
		FileInputStream fis = new FileInputStream(path) ;
		Workbook wb = WorkbookFactory.create(fis) ;
		Sheet sh = wb.getSheet(sheet) ;
		String data = sh.getRow(row).getCell(column).toString() ;
		return data;
	}
	
	public static String[][] multipleData(String path, String sheet) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path) ;
		Workbook wb = WorkbookFactory.create(fis) ;
		Sheet sh = wb.getSheet(sheet) ;
		int row = sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells() ;
		String[][] str = new String[row][column] ;
		for(int i = 0; i< row; i++) {
			for(int j = 0; j<column ; j++) {
				str[i][j] = sh.getRow(i).getCell(j).toString();
			}
		}
		return str ;
	}

}
