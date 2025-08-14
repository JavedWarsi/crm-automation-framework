package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {

	
	//for property File 
	public String getDataFromPropFile(String key) throws IOException {
//		step 1: get the java representation obj of the physical file 
		FileInputStream fis = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\commanData.properties");
//		step 2: by using the obj of property class call load() and load all keys
		Properties pObj = new Properties();
		pObj.load(fis);
		
		String val = pObj.getProperty(key);
		return val;
	}
	
	
	//For Excel File 
	public String getDataFromExcelFile(String shName, int rowNum, int celNum)throws IOException  {
		// Step 6: Read first row only from Excel
				FileInputStream fis2 = new FileInputStream("D:\\Qspiders_Noida\\JavaEclipsProgram\\Vtiger-CRM-E3\\src\\test\\resources\\testScript.xlsx");
				Workbook wb = WorkbookFactory.create(fis2);  //create() will not create anything it open the excel file in read mode 
				
				
				 // Access "calendar" sheet safely
//		        Sheet sh = wb.getSheet("calendar");
//		        if (sh == null) {
//		            System.out.println("Sh 'calendar' not found.");
//		            wb.close();
//		            driver.quit();
//		            return;
//		        }
				
				String value = wb.getSheet(shName).getRow(rowNum).getCell(celNum).getStringCellValue();
//				System.out.println(value);
				return value;

	}
}
