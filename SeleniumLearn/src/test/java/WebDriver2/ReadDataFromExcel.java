package WebDriver2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcel {

	public static void main(String[] args) throws IOException {
	FileInputStream file=new FileInputStream("N:\\Eclipse\\SeleniumLearn\\TestData\\Standard_Table_Cell_Alignment.xlsx");
	@SuppressWarnings("resource")
	XSSFWorkbook books=new XSSFWorkbook(file);
	XSSFSheet sheet=books.getSheet("Sheet1");
	int NumOfRows=sheet.getLastRowNum();
	int NumOfCells=sheet.getRow(1).getLastCellNum();
	System.out.println("Show number of rows: "+NumOfRows);
	System.out.println("Show number of cells: "+NumOfCells);
	for(int i=0;i<=NumOfRows;i++)
	{
		XSSFRow CurentRow=sheet.getRow(i);
	
	for(int c=0;c<NumOfCells;c++)
	{
		XSSFCell Cell=CurentRow.getCell(c);
		System.out.print(Cell.toString()+"\t"+"\t");
	}
	System.out.println();
	}
	books.close();
	file.close();
	}
}
