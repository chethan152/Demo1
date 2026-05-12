
package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String ToReadDataFromExcel(String sheetname,int rowno,int cellno) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/TestScript.xlsx");
		//Open the workBook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		//Get the control of the sheet
		String sh = wb.getSheet(sheetname).getRow(rowno).getCell(cellno).getStringCellValue();
		wb.close();
		return sh;
	}
	
	public int TogetRowCount(String sheetname) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/TestScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetname).getLastRowNum();
		wb.close();
		return rowCount;
	}

}
