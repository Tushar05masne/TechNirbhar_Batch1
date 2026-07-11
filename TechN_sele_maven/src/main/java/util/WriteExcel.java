package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WriteExcel {

    private static final Logger logger = LoggerFactory.getLogger(WriteExcel.class);

    /**
     * Creates a new Excel workbook with sample data using path from config
     */
    public static void writeSampleExcel() {
        Properties config = ConfigReader.load();
        String outputPath = config.getProperty("output.path", "target/generated-resources/example1234.xlsx");

        writeSampleExcel(outputPath);
    }

    /**
     * Creates a new Excel workbook with sample data
     * 
     * @param outputPath Path where the Excel file will be created
     */
    public static void writeSampleExcel(String outputPath) {
        if (outputPath == null || outputPath.isEmpty()) {
            logger.error("Invalid output path provided");
            return;
        }

        try {
            // Create output directory if it doesn't exist
            File outputFile = new File(outputPath);
            File parentDir = outputFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
                logger.info("Created output directory: {}", parentDir.getAbsolutePath());
            }

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("DemoSheet");

            // Create header row
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("SN");
            headerRow.createCell(1).setCellValue("Name");
            headerRow.createCell(2).setCellValue("Age");

            // Sample data
            String[][] data = {
                {"1", "Tushar", "28"},
                {"2", "Mahesh", "38"},
                {"3", "Tejashwini", "23"},
                {"4", "Mitali", "23"},
                {"5", "Monika", "27"}
            };

            // Write data to sheet
            for (int i = 0; i < data.length; i++) {
                Row row = sheet.createRow(i + 1);
                for (int j = 0; j < data[i].length; j++) {
                    Cell cell = row.createCell(j);
                    if (j == 2) { // Age column, write as number
                        cell.setCellValue(Integer.parseInt(data[i][j]));
                    } else {
                        cell.setCellValue(data[i][j]);
                    }
                }
            }

            // Auto-size columns
            for (int i = 0; i < 3; i++) {
                sheet.autoSizeColumn(i);
            }

            // Write to file
            try (FileOutputStream fos = new FileOutputStream(outputPath)) {
                workbook.write(fos);
                workbook.close();
                logger.info("Excel file created successfully at: {}", outputPath);
            }

        } catch (IOException e) {
            logger.error("Error writing Excel file to: {}", outputPath, e);
        }
    }

    /**
     * Appends data to an existing Excel sheet
     * 
     * @param filePath Path to the Excel file
     * @param sheetName Name of the sheet
     * @param rowData Array of values to add as a new row
     */
    public static void appendRow(String filePath, String sheetName, String[] rowData) {
        if (filePath == null || filePath.isEmpty() || sheetName == null || sheetName.isEmpty()) {
            logger.error("Invalid file path or sheet name");
            return;
        }

        try (FileInputStream fis = new FileInputStream(filePath)) {
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                logger.error("Sheet '{}' not found", sheetName);
                workbook.close();
                return;
            }

            int lastRowNum = sheet.getLastRowNum();
            Row newRow = sheet.createRow(lastRowNum + 1);

            for (int i = 0; i < rowData.length; i++) {
                Cell cell = newRow.createCell(i);
                try {
                    // Try to parse as number
                    cell.setCellValue(Double.parseDouble(rowData[i]));
                } catch (NumberFormatException e) {
                    // If not a number, store as string
                    cell.setCellValue(rowData[i]);
                }
            }

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
                workbook.close();
                logger.info("Row appended successfully to: {}", filePath);
            }

        } catch (IOException e) {
            logger.error("Error appending row to Excel file: {}", filePath, e);
        }
    }
}
