package com.AllTestPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.UtilityPackage.PropertyFileUtility;
import com.UtilityPackage.WebDriverUtility;

public class LoginPageFunctionality 
{
	public static String url;
	public static String browser;
	public static String userName;
	public static String password;
	

	public static void main(String[] args)
	{
		try
		{
			PropertyFileUtility property = new PropertyFileUtility();
			WebDriverUtility wdriver = new WebDriverUtility();
			
			browser = property.giveProperty("browser");
			url = property.giveProperty("url");

			wdriver.openBrowser(browser);
			wdriver.openUrl(url);
			wdriver.maximizeWindow();
			wdriver.setWaitingTime(15);
			
			wdriver.getDriver().findElement(By.xpath("//a[@id='btn-make-appointment']"))
			      .click();
			
			userName= wdriver.getDriver().findElement(By.xpath("(//input[@placeholder='Username'])[1]"))
			      .getDomAttribute("value");
			
			password= wdriver.getDriver().findElement(By.xpath("(//input[@placeholder='Password'])[1]"))
					        .getDomAttribute("value");
			
			property.storeProperty("userName", userName);
			property.storeProperty("password", password);
			
			Thread.sleep(2000);
			
			wdriver.getDriver().findElement(By.xpath("//input[@id='txt-username']")).sendKeys(userName);
			
			wdriver.getDriver().findElement(By.xpath("//input[@id='txt-password']")).sendKeys(password);
			
			wdriver.getDriver().findElement(By.xpath("//button[@id='btn-login']")).click();
			
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		
		
		
		
	}

}
