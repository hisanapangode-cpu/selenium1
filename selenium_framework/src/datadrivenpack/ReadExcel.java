package datadrivenpack;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
	//apache poi libraries xssfworkbook
			XSSFWorkbook wb;
			XSSFSheet sheet;
				public ReadExcel(String excelpath)  //CONSTRUCTOR--->(SAME NAME OF FILE NAME)
			{
				
		   try
			  {
			   
			   //POI LIBRARY:4.1.2
		  
			   File src=new File(excelpath);
			   FileInputStream fis=new FileInputStream(src);
			   wb=new XSSFWorkbook(fis);    // SET THE WORKBOOK OF EXCEL
			
			}
			
			catch(Exception e)
			{
				System.out.println(e.getMessage());
				
			}
		}
			public String getData(int sheetnumber,int row,int column)
			{
				//actually fetching data
				sheet=wb.getSheetAt(sheetnumber);
				String data=sheet.getRow(row).getCell(column).getStringCellValue();
				return data;
		}

			public int getRowCount(int sheetIndex)
			{
				int row=wb.getSheetAt(sheetIndex).getLastRowNum();
				
				row=row+1;
				return row;
				
			}

}
