package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//Create an object of java representation file
		FileInputStream fis=new FileInputStream("./src/test/resources/TestScript.xlsx");
		//Open the workBook(Excel) in read mode
		Workbook wb = WorkbookFactory.create(fis);
		//Get the control of the sheet
		Sheet sh = wb.getSheet("Campaign");
		//Get the control of a row
		Row row = sh.getRow(1);
		//Get the control of a cell
		String Campname = row.getCell(2).getStringCellValue();
		String target = row.getCell(3).getStringCellValue();
		
		System.out.println(Campname);
		System.out.println(target);
		
		
		
		

	}

}
