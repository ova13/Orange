package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelReader {

    private static Sheet sheet;
    private static Workbook workbook;
    private static String filePath;

    public static void loadSheet(String path, String sheetName) {
        try (FileInputStream fis = new FileInputStream(path)) {
            filePath = path;
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new RuntimeException("Sheet '" + sheetName + "' not found.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load Excel sheet: " + e.getMessage());
        }
    }

    public static int getRowCount() {
        return (sheet != null) ? sheet.getPhysicalNumberOfRows() : 0;
    }

    public static String[] getLoginData(int rowIndex) {
        Row row = sheet.getRow(rowIndex);
        if (row == null) return new String[]{"", "", ""};
        return new String[]{
            getCellValue(row.getCell(0)), // username
            getCellValue(row.getCell(1)), // password
            getCellValue(row.getCell(2))  // expected_output
        };
    }

    public static String[] getSearchData(int rowIndex) {
        Row row = sheet.getRow(rowIndex);
        if (row == null) return new String[]{"", "", "", ""};
        return new String[]{
            getCellValue(row.getCell(5)), // search_username
            getCellValue(row.getCell(6)), // search_emp_name
            getCellValue(row.getCell(7)), // search_role
            getCellValue(row.getCell(8))  // search_status
        };
    }

    public static void writeResult(int rowIndex, String actualOutput, String result) {
        try {
            Row row = sheet.getRow(rowIndex);
            if (row == null) row = sheet.createRow(rowIndex);

            Cell actualCell = row.getCell(3);
            if (actualCell == null) actualCell = row.createCell(3);
            actualCell.setCellValue(actualOutput);

            Cell resultCell = row.getCell(4);
            if (resultCell == null) resultCell = row.createCell(4);
            resultCell.setCellValue(result);

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to write result to Excel: " + e.getMessage());
        }
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell).trim();
    }
}
