package task_gen_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	 public String getProperty(String key) throws IOException {
	        FileInputStream fis = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\config.properties");
	        Properties prop = new Properties();
	        prop.load(fis);
	        return prop.getProperty(key);
	    }
	
}
