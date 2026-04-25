package WebDriver2;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DynamicDataForExcel {

	public static void main(String[] args) throws IOException {
		FileOutputStream file=new FileOutputStream("N:\\Eclipse\\SeleniumLearn\\TestData\\Dynamic.xlsx");
		XSSFWorkbook book=new XSSFWorkbook();
		XSSFSheet sheet=book.createSheet("Dyan");
		Scanner sc=new Scanner(System.in);
		System.out.println("How many Rows: ");
		int NoOfRows=sc.nextInt();
		System.out.println("How many Columns: ");
		int NoOfCells=sc.nextInt();
		for(int i=0;i<=NoOfRows;i++)
		{
			XSSFRow row=sheet.createRow(i);
			for(int c=0;c<NoOfCells;c++)
			{
				XSSFCell cell=row.createCell(c);
				cell.setCellValue(sc.next());
			}
			
		}
		book.write(file);
		book.close();
		file.close();
		System.out.print("File is created");
	}

}
