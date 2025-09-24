package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis=new FileInputStream("C:\\Users\\Lakshmi\\Desktop\\TestData.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		//Sheet sh=wb.createSheet("Bird");
//		Sheet sh=wb.getSheet("Bird");
//		Row r=sh.createRow(2);
//		Cell cell=r.createCell(3);
//		cell.setCellValue("sparrow");
//		FileOutputStream fos=new FileOutputStream("C:\\Users\\Lakshmi\\Desktop\\TestData.xlsx");
//		wb.write(fos);
		ExcelUtility eUtil=new ExcelUtility();
		eUtil.writeDataToExcelFile("Bird", 3, 0, "sparrow");
		
	}

}
