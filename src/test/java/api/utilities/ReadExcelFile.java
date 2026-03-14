package api.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelFile {

    public static String getCellValue(String fileName, String sheetName,
                                      int rowNo, int cellNo) {

        String value = "";

        try (FileInputStream inputStream = new FileInputStream(fileName);
             XSSFWorkbook workBook = new XSSFWorkbook(inputStream)) {

            XSSFSheet sheet = workBook.getSheet(sheetName);

            if (sheet == null)
                return "";

            XSSFRow row = sheet.getRow(rowNo);
            if (row == null)
                return "";

            XSSFCell cell = row.getCell(cellNo);
            if (cell == null)
                return "";

            CellType cellType = cell.getCellType();

            switch (cellType) {

                case STRING:
                    value = cell.getStringCellValue();
                    break;

                case NUMERIC:
                    // Remove decimal (.0) for whole numbers
                    value = String.valueOf((long) cell.getNumericCellValue());
                    break;

                case BOOLEAN:
                    value = String.valueOf(cell.getBooleanCellValue());
                    break;

                case BLANK:
                    value = "";
                    break;

                default:
                    value = "";
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return value;
    }


    public static int getRowCount(String fileName, String sheetName) {

        try (FileInputStream inputStream = new FileInputStream(fileName);
             XSSFWorkbook workBook = new XSSFWorkbook(inputStream)) {

            XSSFSheet sheet = workBook.getSheet(sheetName);

            if (sheet == null)
                return 0;

            return sheet.getLastRowNum() + 1;

        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }


    public static int getColCount(String fileName, String sheetName) {

        try (FileInputStream inputStream = new FileInputStream(fileName);
             XSSFWorkbook workBook = new XSSFWorkbook(inputStream)) {

            XSSFSheet sheet = workBook.getSheet(sheetName);

            if (sheet == null)
                return 0;

            XSSFRow row = sheet.getRow(0);
            if (row == null)
                return 0;

            return row.getLastCellNum();

        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
