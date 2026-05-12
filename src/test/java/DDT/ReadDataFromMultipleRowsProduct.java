package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromMultipleRowsProduct {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Product");
		int rowcount = sh.getLastRowNum();
		
		for(int i=1;i<=rowcount;i++)
		{
		String prodname = sh.getRow(i).getCell(0).getStringCellValue();
		String quantity = sh.getRow(i).getCell(1).getStringCellValue();
		String price = sh.getRow(i).getCell(2).getStringCellValue();
		System.out.println(prodname+" "+quantity+" "+price);
		}
	}

}
