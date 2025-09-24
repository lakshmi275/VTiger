package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	/**
	 * 
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String getDataFromExcelFile(String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
		/*FileInputStream fis=new FileInputStream(IpathUtility.vTigerExcelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell cell=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String value= df.formatCellValue(cell);
		return value;*/
		FileInputStream fis=new FileInputStream(IpathUtility.vTigerExcelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell cell=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String value=df.formatCellValue(cell);
		return value;

	}
   
	/**
	 * 
	 * @param sheetName
	 * @param rowStartIndex
	 * @param cellStartIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public List<String> getMultipleDataFromExcelFile(String sheetName,int rowStartIndex,int cellStartIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(IpathUtility.vTigerExcelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetName);
		DataFormatter df=new DataFormatter();
		List<String>a1=new ArrayList<String>();
		 for(int i=0;i<=sh.getLastRowNum();i++)
		 {
			 Row r=sh.getRow(i);
			 for (int j=0;j<=r.getLastCellNum();j++)
			  {
				  Cell cell=r.getCell(j);
				  a1.add(df.formatCellValue(cell));
						  
			  }
		 }
		return a1;
			
	}
	
	/**
	 * This is a generic method to write data in a cell to excel file for a existing sheet and existing row
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @param value
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public void writeDataToExcelFile(String sheetName,int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(IpathUtility.vTigerExcelPath);
		Workbook wb=WorkbookFactory.create(fis);
		//Sheet sh=wb.createSheet();
		Sheet sh=wb.getSheet(sheetName);
		Row r=sh.getRow(rowIndex);
		Cell cell=r.createCell(cellIndex);
		cell.setCellValue(value);
		FileOutputStream fos=new FileOutputStream(IpathUtility.vTigerExcelPath);
		wb.write(fos);
	}
	
	/**
	 * This is a generic method to write data in a cell to excel file for a existing sheet and creating a new row
	 * @param SheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @param value
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public void writeDataToExcelFileByCreatingRow(String SheetName,int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(IpathUtility.vTigerExcelPath);
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(SheetName);
		Row r=sh.createRow(rowIndex);
		Cell cell= r.createCell(cellIndex);
		cell.setCellValue(value);
		FileOutputStream fos= new FileOutputStream(IpathUtility.vTigerExcelPath);
		wb.write(fos);
	}
	}

