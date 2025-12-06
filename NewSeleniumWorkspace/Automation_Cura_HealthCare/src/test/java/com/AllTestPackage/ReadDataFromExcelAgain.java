package com.AllTestPackage;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelAgain 
{

	public static void main(String[] args) throws Exception
	{

		FileInputStream fis = new FileInputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sheet = wb.getSheet("ReportSheet");
		
		int rowCount = sheet.getLastRowNum();
		
		for(int r = 1; r<= rowCount; r++)
		{
			System.out.println(sheet.getRow(r).getCell(0).getStringCellValue());
		}
		
			}

}
