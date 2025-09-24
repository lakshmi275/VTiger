package practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.eventusermodel.XSSFSheetXMLHandler;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws IOException {
		//FileInputStream fis=new FileInputStream("C:\\Users\\Lakshmi\\Desktop\\TestData.xlsx");
//		XSSFWorkbook wb=new XSSFWorkbook(fis);
//		XSSFSheet sh= wb.getSheet("Animal");
//		XSSFRow r=sh.getRow(1);
//		XSSFCell cell=r.getCell(3);
//		String value=cell.getStringCellValue();
		//String value= new XSSFWorkbook(fis).getSheet("Animal").getRow(1).getCell(3).getStringCellValue();
		//System.out.println(value);
		FileInputStream fis=new FileInputStream("C:\\Users\\Lakshmi\\Desktop\\TestData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		ExcelUtility eUtil=new ExcelUtility();
		String value=eUtil.getDataFromExcelFile("Animal", 0, 0);
		System.out.println(value);	
	}

}
