package util;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReadExcel {

    private static final Logger logger = LoggerFactory.getLogger(ReadExcel.class);

    /**
     * Reads all cell values from a specific sheet in an Excel file
     * 
     * @param filePath Path to the Excel file
     * @param sheetName Name of the sheet to read
     */
    public static void readAllCells(String filePath, String sheetName) {
        if (filePath == null || filePath.isEmpty() || sheetName == null || sheetName.isEmpty()) {
            logger.error("Invalid file path or sheet name provided");
            return;
        }

        try (FileInputStream fis = new FileInputStream(filePath)) {
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                logger.error("Sheet '{}' not found in file '{}'", sheetName, filePath);
                return;
            }

            int numberOfRows = sheet.getPhysicalNumberOfRows();
            logger.info("Total number of rows: {}", numberOfRows);

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                logger.error("Header row is null");
                return;
            }

            int numberOfColumns = headerRow.getPhysicalNumberOfCells();
            logger.info("Total number of columns: {}", numberOfColumns);

            // Iterate through rows and cells
            for (int i = 0; i < numberOfRows; i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    logger.debug("Row {} is null, skipping", i);
                    continue;
                }

                for (int j = 0; j < numberOfColumns; j++) {
                    Cell cell = row.getCell(j);
                    if (cell != null) {
                        logger.info("Cell [{}][{}] = {}", i, j, cell);
                    }
                }
            }

            workbook.close();
            logger.info("Successfully read Excel file: {}", filePath);

        } catch (IOException e) {
            logger.error("Error reading Excel file: {}", filePath, e);
        }
    }

    /**
     * Reads a specific cell value from an Excel file
     * 
     * @param filePath Path to the Excel file
     * @param sheetName Name of the sheet
     * @param rowIndex Row index (0-based)
     * @param colIndex Column index (0-based)
     * @return Cell value as String or null if not found
     */
    public static String readCell(String filePath, String sheetName, int rowIndex, int colIndex) {
        if (filePath == null || filePath.isEmpty() || sheetName == null || sheetName.isEmpty()) {
            logger.error("Invalid file path or sheet name provided");
            return null;
        }

        try (FileInputStream fis = new FileInputStream(filePath)) {
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                logger.error("Sheet '{}' not found", sheetName);
                workbook.close();
                return null;
            }

            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                logger.error("Row {} not found", rowIndex);
                workbook.close();
                return null;
            }

            Cell cell = row.getCell(colIndex);
            if (cell == null) {
                logger.error("Cell at [{}][{}] is null", rowIndex, colIndex);
                workbook.close();
                return null;
            }

            String cellValue = cell.toString();
            workbook.close();
            logger.info("Read cell [{}][{}]: {}", rowIndex, colIndex, cellValue);
            return cellValue;

        } catch (IOException e) {
            logger.error("Error reading Excel file: {}", filePath, e);
        }
        return null;
    }

}
