package com.qa.api.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory; 
import  org.apache.poi.ss.usermodel.Sheet;

public class ExcelUtil {

	private static String TEST_DATA_FILE_PATH = "./src/test/resources/testdata/APITestData.xlsx";
	
	private static Workbook book;
	
	private static Sheet sheet;
	
	public static Object[][] readData(String sheetName) {
		
		Object data[][] = null;
		int rowCount = 0;
		int colCount = 0;
		
		try {
			FileInputStream fis = new FileInputStream(TEST_DATA_FILE_PATH);
			
			book = WorkbookFactory.create(fis);
			
			sheet = book.getSheet(sheetName);
			rowCount = sheet.getLastRowNum();
			colCount = sheet.getRow(0).getLastCellNum();
			
			data =new Object[rowCount][colCount];
			
			for(int i=0; i<rowCount; i++) {
				
				for(int j=0; j<colCount; j++) {
					data[i][j] = sheet.getRow(i+1).getCell(j).toString();
				}
			}
			
			
			
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
			
		} catch (EncryptedDocumentException e) {
			
			e.printStackTrace();
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		return data;
		
	}
	
}
