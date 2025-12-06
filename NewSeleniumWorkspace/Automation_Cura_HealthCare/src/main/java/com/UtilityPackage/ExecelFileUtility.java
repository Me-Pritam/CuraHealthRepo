package com.UtilityPackage;

import java.io.FileInputStream;
import java.io.FileOutputStream;


import org.apache.poi.ss.usermodel.*;

public class ExecelFileUtility
{
	public FileInputStream  fis;
	public FileOutputStream fos;

	public Workbook wb;
	public Sheet sheet;
	public Row row;
	public Cell cell;


	public void createNewSheet(String name)
	{
		try 
		{
			fis = new FileInputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			wb = WorkbookFactory.create(fis);

			sheet = wb.createSheet(name);

			fos = new FileOutputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			wb.write(fos);

			wb.close();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}		
	}

	public void createNewRow(String name, int num)
	{
		try 
		{
			fis = new FileInputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			wb = WorkbookFactory.create(fis);

			sheet = wb.getSheet(name);

			row = sheet.createRow(num);

			fos = new FileOutputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			wb.write(fos);

			wb.close();

		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}

	}

	public void createNewCell(String name, int rowNum, int cellNum,String data)
	{
		try 
		{
			fis = new FileInputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			wb = WorkbookFactory.create(fis);

			sheet = wb.getSheet(name);
			
			row = sheet.getRow(rowNum);
			
			cell = row.createCell(cellNum);
			
			cell.setCellValue(data);
			
			fos = new FileOutputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			wb.write(fos);

			wb.close();
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	public String readData(String sheetName, int rowNum, int cellNum)
	{
		try
		{
			fis = new FileInputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			wb = WorkbookFactory.create(fis);

			sheet = wb.getSheet(sheetName);
			
			row = sheet.getRow(rowNum);
			
			cell = row.getCell(cellNum);
			
			return cell.getStringCellValue();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return null;
	}
}
