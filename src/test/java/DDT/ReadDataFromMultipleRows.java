package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromMultipleRows {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Mobile");
		int rowcount = sh.getLastRowNum();
		System.out.println(rowcount);
		
		for(int i=1;i<=rowcount;i++)
		{
		String prodcat = sh.getRow(i).getCell(0).getStringCellValue();
		String prodname = sh.getRow(i).getCell(1).getStringCellValue();
		System.out.println(prodcat+"==="+prodname);
		}
		
	}

}
