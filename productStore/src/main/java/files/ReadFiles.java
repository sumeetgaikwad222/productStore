package files;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFiles {
	
	public String readConfig(String path, String key) throws IOException
	{
		FileInputStream fis = new FileInputStream(path);
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
	}
	public String readExcel(String path, String sheetname, int rows, int columns) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetname);
		Row row = sheet.getRow(rows);
		Cell cells = row.getCell(columns);
		
		DataFormatter df = new DataFormatter();
		String cel = df.formatCellValue(cells);
		return cel;
	}
	public String writeExcel(String path, String sheetname, int rows, int columns, String data) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetname);
		Row row = sheet.getRow(rows);
		Cell cell = row.getCell(columns);
		cell.setCellValue(data);
		
		FileOutputStream fos = new FileOutputStream(path);
		wb.write(fos);
		
		fis.close();
		fos.close();
		wb.close();
		return data;
	}
	public int getlastrow(String path, String sheetname) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetname);
		int lastrow = sheet.getLastRowNum();
		fis.close();
		wb.close();
		return lastrow;
	}
	public int getLastColumn(String path, String sheetName)
            throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);

        Row row = sheet.getRow(0); // usually header row
        int lastColumn = row.getLastCellNum(); // 1-based

        wb.close();
        return lastColumn;
    }
}
