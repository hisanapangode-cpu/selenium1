package Hybridpack;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelUtils {
	Workbook wb;
    Sheet sheet;

    public ExcelUtils(String excelPath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(excelPath);
            wb = WorkbookFactory.create(fis);
            sheet =  wb.getSheet(sheetName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCellData(int rowNum, int colNum) {
    	
        //return sheet.getRow(row).getCell(col).getStringCellValue();
    	
    	  try {
    		  //TRY HANDLES NULL VALUE
              Row row = sheet.getRow(rowNum);
              if (row == null) {
                  return ""; // Empty if row is null
              }
              Cell cell = row.getCell(colNum);
              if (cell == null) {
                  return ""; // Empty if cell is null
              }

              // Use DataFormatter to convert all cell types to String
              DataFormatter formatter = new DataFormatter();
              return formatter.formatCellValue(cell);

          } catch (Exception e) {
              e.printStackTrace();
              return ""; // Return empty string if any exception occurs
          }
    }

    public int getRowCount() {
        return sheet.getLastRowNum();
    }

}
