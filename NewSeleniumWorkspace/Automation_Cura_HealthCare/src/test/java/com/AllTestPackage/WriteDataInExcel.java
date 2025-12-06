package com.AllTestPackage;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.UtilityPackage.ExecelFileUtility;

public class WriteDataInExcel 
{

	public static void main(String[] args)
	{
		try 
		{
			ExecelFileUtility excel = new ExecelFileUtility();
			
			excel.createNewSheet("DemoSheet");
			Thread.sleep(1000);
			excel.createNewRow("DemoSheet",0);
			Thread.sleep(1000);
			excel.createNewCell("DemoSheet", 0, 0, "DemoText");
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}

}
