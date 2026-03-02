package com.app.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	public static Object[][] getExcelData(String filePath, String sheet1) throws IOException {
		File f =new File("C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Feb_2026\\src\\test\\resources\\Testdata\\Dataprovider excel.xlsx");
        FileInputStream fis = new FileInputStream(f);
        try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
			XSSFSheet sheet = workbook.getSheet(sheet1);

			int rowCount = sheet.getPhysicalNumberOfRows();
			int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

			Object[][] data = new Object[rowCount - 1][colCount];

			for (int i = 1; i < rowCount; i++) {
			    XSSFRow row = sheet.getRow(i);
			    for (int j = 0; j < colCount; j++) {
			        data[i - 1][j] = row.getCell(j).toString();
			    }
			}
		}
		return data;
	}
}
   

