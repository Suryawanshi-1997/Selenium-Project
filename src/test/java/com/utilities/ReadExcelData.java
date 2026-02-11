package com.utilities;

import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	public static String[][] main(String[] args) throws IOException {
		{
		DataFormatter formatter= new DataFormatter();
		String path= System.getProperty("user.dir")+"\\src\\main\\resources\\TestData.xlsx";
		XSSFWorkbook workbook= new XSSFWorkbook(path);
		XSSFSheet sheet=workbook.getSheet("LoginTestData");
		
		// fetch the single data from excel
		//System.out.println(sheet.getRow(1).getCell(1).getStringCellValue());
	//	System.out.println(sheet.getRow(1).getCell().;
		
	int Numberofrows=sheet.getLastRowNum();
	int NumberofColoumns=sheet.getRow(0).getLastCellNum();
	
	String data [][] = new String[Numberofrows] [NumberofColoumns];
	for(int i = 0; i<Numberofrows; i++) 
	{
		XSSFRow row=sheet.getRow(i+1);
	for(int j = 0; j<NumberofColoumns; j++)
	{
		XSSFCell cell=row.getCell(j);
	data[i][j] =formatter.formatCellValue(cell);
	
	return data;
	}

	}
	
		System.out.println();
		return data;
	}

		
	}

	public static String[][] readExcel() {
		// TODO Auto-generated method stub
		return null;
	}


}
