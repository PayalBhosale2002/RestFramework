package ApachePOii;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileCreationUsingApachiPoi {

    public static void main(String[] args) throws IOException {

        // 1. Create workbook
        XSSFWorkbook workbook = new XSSFWorkbook();

        // 2. Create sheet
        XSSFSheet sheet = workbook.createSheet("LoginData");

        // 3. Create header row
        sheet.createRow(0);
        sheet.getRow(0).createCell(0).setCellValue("Username");
        sheet.getRow(0).createCell(1).setCellValue("Password");

        // 4. Create data row
        sheet.createRow(1);
        sheet.getRow(1).createCell(0).setCellValue("admin");
        sheet.getRow(1).createCell(1).setCellValue("admin123");

        // 5. Write data to Excel file
        FileOutputStream fos = new FileOutputStream(
                "C:\\Users\\scs\\eclipse-workspace\\RestFramework\\Excelss\\LoginData.xlsx");

        workbook.write(fos);

        // 6. Close resources
        fos.close();
        workbook.close();

        System.out.println("Excel file created successfully");
    }
}
