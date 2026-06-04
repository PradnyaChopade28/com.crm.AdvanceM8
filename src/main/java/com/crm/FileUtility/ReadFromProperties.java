package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.crm.Data.Path;

public class ReadFromProperties {
	public static String singleData(String key) throws IOException {
		Properties prop = new Properties() ;
		Path path = new Path() ;
		FileInputStream fis = new FileInputStream(path.getConPath()) ;
		prop.load(fis);
		String data = prop.getProperty(key);
		return data ;
		
	}

}
