package com.AllTestPackage;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.UtilityPackage.PropertyFileUtility;
import com.UtilityPackage.WebDriverUtility;

public class RegisterDiseasesWithDate 
{
	public static String browser;
	public static String url;
	public static String userName;
	public static String password;

	public static void main(String[] args)
	{
		try
		{
			PropertyFileUtility property = new PropertyFileUtility();

			WebDriverUtility wdu = new WebDriverUtility();

			browser = property.giveProperty("browser");
			url = property.giveProperty("url");
			userName = property.giveProperty("userName");
			password = property.giveProperty("password");

			wdu.openBrowser(browser);
			wdu.openUrl(url);
			wdu.maximizeWindow();
			wdu.setWaitingTime(25);

			wdu.getDriver().findElement(By.xpath("//a[@id='btn-make-appointment']"))
			.click();

			wdu.getDriver().findElement(By.xpath("//input[@id='txt-username']"))
			.sendKeys(userName);

			wdu.getDriver().findElement(By.xpath("//input[@id='txt-password']"))
			.sendKeys(password);

			wdu.getDriver().findElement(By.xpath("//button[@id='btn-login']"))
			.click();

			FileInputStream fis = new FileInputStream("./src/test/resources/com/TestData/CuraHealthCareReportSheet.xlsx");

			Workbook wb = WorkbookFactory.create(fis);

			Sheet sheet = wb.getSheet("ReportSheet");

			int rowCount = sheet.getLastRowNum();

			for(int r=1;r<=rowCount;r++)
			{
				Row row = sheet.getRow(r);

				String dateValue = row.getCell(0).getStringCellValue();

				String commentvalue = row.getCell(1).getStringCellValue();

				WebElement calendarInputField = wdu.getDriver().findElement(By.xpath("//input[@id='txt_visit_date']"));

				WebElement commentInputField = wdu.getDriver().findElement(By.xpath("//textarea[@id='txt_comment']"));

				WebElement bookAppointButton = wdu.getDriver().findElement(By.xpath("//button[@id='btn-book-appointment']"));

				calendarInputField.sendKeys(dateValue);
				Thread.sleep(1000);
				commentInputField.sendKeys(commentvalue);
				Thread.sleep(1000);
				bookAppointButton.click();
				Thread.sleep(2000);

				if (r==rowCount)
				{
					break;
				}

				wdu.getDriver().findElement(By.xpath("//a[contains(@href,'https://katalon-demo-cura.herokuapp.com/')]"))
				.click();
				Thread.sleep(1000);

				wdu.getDriver().findElement(By.xpath("//a[@id='btn-make-appointment']"))
				.click();




			}

		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}


	}

}
