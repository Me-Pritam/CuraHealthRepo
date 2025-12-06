package com.AllTestPackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel 
{

	public static void main(String[] args)
	{
		try
		{
			FileInputStream fis = new FileInputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");
			
			Workbook wb = WorkbookFactory.create(fis);
			
			Sheet sheet = wb.getSheet("ReportSheet");
			
			int rowNum = sheet.getLastRowNum();
			
			Row labelRow = sheet.getRow(0);
			
			int cellNum = labelRow.getLastCellNum();
			
			for(int i = 0; i <= rowNum; i++)
			{
				Row row = sheet.getRow(i);
				
				for(int j =0;j<cellNum; j++ )
				{
					Cell cell = row.getCell(j);
					
					System.out.print(cell.getStringCellValue()+" ");
				}
				
				System.out.println();
				
				
			}
			
			
		} 
		catch (FileNotFoundException e)
		{
			e.printStackTrace();
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		

	}

}
