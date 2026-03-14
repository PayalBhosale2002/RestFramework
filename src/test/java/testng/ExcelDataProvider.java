package testng;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelDataProvider {

	@DataProvider(name="logindata")
    public String[][] getdata() throws IOException {

        File excelFile = new File(
                "C:\\Users\\scs\\eclipse-workspace\\RestFramework\\Excelss\\LoginData.xlsx");

        System.out.println("File exists: " + excelFile.exists());

        FileInputStream fis = new FileInputStream(excelFile);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheetAt(0);

        System.out.println("Sheet Name: " + sheet.getSheetName());

        int rowCount = sheet.getPhysicalNumberOfRows();   // includes header
        int columnCount = sheet.getRow(0).getLastCellNum();

        // Excluding header
        String[][] data = new String[rowCount - 1][columnCount];

        for (int i = 1; i < rowCount; i++) {        // start from row 1
            for (int j = 0; j < columnCount; j++) {

                data[i - 1][j] = sheet.getRow(i).getCell(j).getStringCellValue();
                System.out.print(data[i - 1][j] + "  ");
            }
            System.out.println();
        }

        workbook.close();
        fis.close();
		return data;
    }
}
