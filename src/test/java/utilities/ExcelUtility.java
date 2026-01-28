package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet ;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;
	String path;
//this constructor we have created to pass the path of excel file single time so that in every meth
//we no need to ass the path again and again	
	public ExcelUtility(String path) {
		this.path = path;
	}
	
	public int getRowCount(String sheetname) throws IOException {
		fi=new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetname);
		int rowCount = sheet.getLastRowNum();
		fi.close();
		workbook.close();
		return rowCount;
	}
	
	public int getCellCount(String sheetname,int rownum) throws IOException {
		fi=new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetname);
		row = sheet.getRow(rownum);
		int cellCount = row.getLastCellNum();
		fi.close();
		workbook.close();
		return cellCount;
	}
	
	public String getCellData(String sheetname,int rownum,int cellnum) throws IOException {
		fi=new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetname);
		row = sheet.getRow(rownum);
		cell = row.getCell(cellnum);
		
        DataFormatter formatter = new DataFormatter();
		String data;
		
		try {
			data = formatter.formatCellValue(cell);//Returns the formatted value of a cell as a String regardless
		}
		catch(Exception e) {
			data="";//this is the handling if blank data exist in cells it will set them to emoty string
		}
				
		fi.close();
		workbook.close();
		return data;
	}
	
	public void setCellData(String sheetname,int rowNum,int colnum,String data) throws IOException {
		
		File xlfile = new File(path);
		if(!xlfile.exists()) {//if file not exist then create new file
			workbook=new XSSFWorkbook();
			fo=new FileOutputStream(path);
			workbook.write(fo);
		}
		
		fi = new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		
		if(workbook.getSheetIndex(sheet) == -1)//if sheet not exist then create new sheet
			workbook.createSheet(sheetname);
			sheet=workbook.getSheet(sheetname);

			if(sheet.getRow(rowNum)==null)//if row not exist then create new row
				sheet.createRow(rowNum);
			row=sheet.getRow(rowNum);
			
			cell=row.createCell(colnum);
			cell.setCellValue(data);
			fo=new FileOutputStream(path);
			workbook.write(fo);
			workbook.close();
			fi.close();
			fo.close();
			
		}
		
		public void fillGreenColor(String sheetname,int rowNum,int colnum) throws IOException {
			
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			sheet = workbook.getSheet(sheetname);
			row = sheet.getRow(rowNum);
			cell = row.getCell(colnum);
			
			style = workbook.createCellStyle();
			
			style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			cell.setCellStyle(style);
			fo = new FileOutputStream(path);
			workbook.write(fo);
			workbook.close();
			fi.close();
			fo.close();
			
		}
		
	public void fillRedColor(String sheetname,int rowNum,int colnum) throws IOException {
			
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			sheet = workbook.getSheet(sheetname);
			row = sheet.getRow(rowNum);
			cell = row.getCell(colnum);
			
			style = workbook.createCellStyle();
			
			style.setFillForegroundColor(IndexedColors.RED.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			cell.setCellStyle(style);
			fo = new FileOutputStream(path);
			workbook.write(fo);
			workbook.close();
			fi.close();
			fo.close();
	}
	
	
	
	
	
	
}
