package ExcelUtils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.rmi.AccessException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelPack {
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;
	
	public static int getRowCount(String xlfile,String xlsheet) throws IOException
	{
				
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		int RowCount=ws.getLastRowNum();
		wb.close();
		fi.close();
		return RowCount;
		
	}
	public static int getCellCount(String xlfile, String xlsheet, int rowNum) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rowNum);
		int CellCount=ws.getLastRowNum();
		wb.close();
		fi.close();
		return CellCount;
	}
	public static String setCellData(String xlfile, String xlsheet, int rowNum, int colNum) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);	
		row=ws.getRow(rowNum);
		cell=row.getCell(colNum);
	String data;
	try
	{
		//data=cell.toString()
	DataFormatter formatter=new DataFormatter();
	data=formatter.formatCellValue(cell); //returns the formatted value of a cell as a string 
	
	}
		catch(Exception e)
	{
			data="";
	}
		wb.close();
		fi.close();
		return data;
	}
	public static int getCellData(String xlfile,String xlsheet, int rowNum, int colNum, String data) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rowNum);
		cell=row.createCell(colNum);
		cell.setCellValue(data);
		fo=new FileOutputStream(xlfile);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
		return colNum;
	}
	public static int FillGreenColor(String xlfile,String xlsheet, int rowNum, int colNum) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rowNum);
		cell=row.getCell(colNum);
		style=wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		fo=new FileOutputStream(xlfile);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
		return colNum;
	}
	public static void FillRedColor(String xlfile,String xlsheet,int rowNum,int colNum) throws IOException
	{
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(xlfile);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rowNum);
		cell=row.getCell(colNum);
		style=wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		fo=new FileOutputStream(xlfile);
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
	}
	public static String getCellData(String filePath, String string, int i, int j) {
		// TODO Auto-generated method stub
		return null;
	}
	}

