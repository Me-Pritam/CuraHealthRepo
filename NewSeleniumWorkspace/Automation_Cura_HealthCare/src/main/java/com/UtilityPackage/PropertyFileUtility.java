package com.UtilityPackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility
{
	public Properties property = new Properties();

	public 	FileInputStream fis ;

	
	public String giveProperty(String key)
	{
		
		try
		{
			fis = new FileInputStream("./src/test/resources/com/CommonData/CuraHealthCare_Property.properties");
			property.load(fis);


			return property.getProperty(key);
		}
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}

		return null;
	}

	public void storeProperty(String key, String value)
	{
		try
		{
			fis = new FileInputStream("./src/test/resources/com/CommonData/CuraHealthCare_Property.properties");

			property.load(fis);

			FileOutputStream fos = new FileOutputStream("./src/test/resources/com/CommonData/CuraHealthCare_Property.properties");

			property.setProperty(key, value);

			property.store(fos, "Propery file updated");

			fos.close();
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
