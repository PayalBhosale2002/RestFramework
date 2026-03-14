package ApachePOii;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fss=new FileInputStream("C:\\Users\\scs\\eclipse-workspace\\RestFramework\\Excelss\\RoughFile.xlsx");
		Workbook ws=WorkbookFactory.create(fss);
		org.apache.poi.ss.usermodel.Sheet sheet = ws.getSheet("First");
		
		int lastRow=sheet.getLastRowNum();
		System.out.println("Total Rows Present in The excel:"+lastRow);
		
		for(int i=0;i<=lastRow;i++)
		{
			Row row=sheet.getRow(i);
			 if( row==null)
			 {
				 continue;
			 }
			 int lastcell=row.getLastCellNum();
			 System.out.println("LastCell:"+lastcell);
			 for(int j=0;j<lastcell;j++)
			 {
				 String cell="";
				 Cell c=row.getCell(j);
				 System.out.println("Cell:"+c.getCellType());
				 String value="";
				 CellType type=c.getCellType();
				 switch (c.getCellType()) {
	                case STRING:
	                    value = c.getStringCellValue();
	                    break;
	                case NUMERIC:
	                    value = String.valueOf(c.getNumericCellValue());
	                    break;
	                case BOOLEAN:
	                    value = String.valueOf(c.getBooleanCellValue());
	                    break;
	                case FORMULA:
	                    value = c.getCellFormula();
	                    break;
	                case BLANK:
	                    value = "";
	                    break;
				 
			 }
				 System.out.print(value + " | ");
			    }
			
		}
		
		
	}

}
