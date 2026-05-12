package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileUtility {

	
		public String toReadDataFromPropertiesFile(String key) throws Throwable
		{
		 FileInputStream fis=new FileInputStream("./src/test/resources/Commondata.properties");
		 Properties p=new Properties();
		 p.load(fis);
 		 String value=p.getProperty(key);
		 return value;
		}
		
		
	}


