package com.app.test;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Dataprovider {

	public Object[] [] getdata() throws IOException{
		String path = "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Feb_2026\\src\\test\\resources\\Testdata\\Dataprovider excel.xlsx";
		return ExcelUtils.getExcelData(path, "sheet1");
		
	}

}
