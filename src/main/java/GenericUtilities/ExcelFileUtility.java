package GenericUtilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	
	public Workbook wb;
	public String fetchDataFromExcelFile(String sheetname, int rowindex, int cellindex) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/VTigerTestData1.xlsx");
		wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rowindex).getCell(cellindex).toString();
		return data;
	}
	
	public void writeBackDataToNewRow(String sheetname, int rowindex, int cellindex,String data) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/VTigerTestData1.xlsx");
		wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		sh.createRow(rowindex).createCell(cellindex).setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./src/test/resources/VTigerTestData1.xlsx");
		wb.write(fos);
	}
	
	public void writeBackDataToExistingRow(String sheetname, int rowindex, int cellindex,String data) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/VTigerTestData1.xlsx");
		wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		sh.getRow(rowindex).createCell(cellindex).setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./src/test/resources/VTigerTestData1.xlsx");
		wb.write(fos);
	}
	
	public void closeTheExcel() throws IOException 
	{
		wb.close();
		
	}

	
	
}
