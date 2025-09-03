 package utilities;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet; 
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;




import java.io.FileInputStream;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    private Workbook workbook;
	public Logger logger = LogManager.getLogger(this.getClass());
    /**
     * Loads the Excel file and sheet into memory.
     *
     * @param filePath  The full path to the Excel file
     * @param sheetName The name of the sheet to load
     */
    public void setExcelFile(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        logger.info("excel file is running");
        
        workbook = new XSSFWorkbook(fis);
        if (workbook.getSheet(sheetName) == null) {
            throw new RuntimeException("❌ Sheet '" + sheetName + "' not found in file: " + filePath);
        }
        fis.close();
        System.out.println("✅ Loaded Excel File: " + filePath + ", Sheet: " + sheetName);
    }

    /**
     * Returns the number of data rows (excluding header)
     */
    public int getRowCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        return sheet.getLastRowNum(); // zero-based index, excludes header
    }

    /**
     * Returns the number of columns in a specific row
     */
    public int getCellCount(String sheetName, int rowNum) {
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        if (row == null) return 0;
        return row.getLastCellNum();
    }

    /**
     * Fetches data from a specific cell as String
     */
    public String getCellData(String sheetName, int rowNum, int colNum) {
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        if (row == null) return "";
        Cell cell = row.getCell(colNum);
        if (cell == null) return "";
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }

    /**
     * Fetches all data from sheet as 2D Object array for TestNG DataProvider
     */
    public Object[][] getTestData(String sheetName) {
        int totalRows = getRowCount(sheetName); // excludes header
        int totalCols = getCellCount(sheetName, 0); // header row to get column count

        Object[][] data = new Object[totalRows][totalCols];

        for (int i = 1; i <= totalRows; i++) { // start from 1 to skip header
            for (int j = 0; j < totalCols; j++) {
                data[i - 1][j] = getCellData(sheetName, i, j);
            }
        }
        return data;
    }
}

        
        
        
        
        
        

      /*  public ExcelUtils(String path) {
            this.path = path;
        }

        public int getRowCount(String sheetName) throws IOException {
            fi = new FileInputStream(path);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(sheetName);
            int rowcount = sheet.getLastRowNum();
            workbook.close();
            fi.close();
            return rowcount;
        }
        
        
        
        public int getCellCount(String sheetName, int rownum) throws IOException {
            fi = new FileInputStream(path);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(sheetName);
            row = sheet.getRow(rownum);
            int cellcount = row.getLastCellNum();
            workbook.close();
            fi.close();
            return cellcount;
        }

        
        public String getCellData(String sheetName, int rownum, int colnum) throws IOException {
            fi = new FileInputStream(path);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(sheetName);
            row = sheet.getRow(rownum);
            cell = row.getCell(colnum);

            DataFormatter formatter = new DataFormatter();
            String data;
            try {
                data = formatter.formatCellValue(cell); // Returns the formatted value as String
            } catch (Exception e) {
                data = "";
            }
            workbook.close();
            fi.close();
            return data;
        }     
        
        public String[][] getTestData(String Sheetname) throws IOException {
            
           

            int totalrows = getRowCount(Sheetname);
            int totalcols = getCellCount(Sheetname , 2);
            
            System.out.println("Sheet: " + Sheetname);
            System.out.println("Total Rows (excluding header): " + totalrows);
            System.out.println("Total Columns: " + totalcols);
            
            

            String logindata[][] = new String[totalrows][totalcols]; // 2D array

            for (int i = 1; i <= totalrows; i++) { // Rows
                for (int j = 0; j < totalcols; j++) { // Columns
                	String cellData  = getCellData(Sheetname, i, j);
                   logindata[i - 1][j] = cellData;

                   System.out.print("Row " + i + " Col " + j + " = " + cellData + " | ");
                }
                System.out.println(); 
            }
            return logindata; // Returning 2D array
        }


    // Get data in 2D array for DataProvider
    /* public Object[][] getTestData() {
        int rows = getRowCount();
        int cols = getColumnCount();

        Object[][] data = new Object[rows - 1][cols]; // excluding header

        for (int i = 1; i < rows; i++) { // start from 1 to skip header
            for (int j = 0; j < cols; j++) {
               data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }
        return data;
    }*/
        

	
	
	
	
	
	
	
