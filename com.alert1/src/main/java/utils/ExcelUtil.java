package utils;

import java.io.InputStream;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtil {

    XSSFWorkbook workbook;
    XSSFSheet sheet;

    public ExcelUtil(String fileName) {
        try {
            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream(fileName);

            workbook = new XSSFWorkbook(is);
            sheet = workbook.getSheetAt(0);

        } catch (Exception e) {
            System.out.println("Error loading Excel file");
            e.printStackTrace();
        }
    }

    public String getData(int row, int col) {
        return sheet.getRow(row).getCell(col).toString();
    }
}