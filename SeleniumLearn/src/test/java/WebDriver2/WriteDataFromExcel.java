package WebDriver2;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataFromExcel {

	public static void main(String[] args) throws IOException {
		FileOutputStream file=new FileOutputStream("N:\\Eclipse\\SeleniumLearn\\TestData\\write.xlsx");
		XSSFWorkbook book=new XSSFWorkbook();
		XSSFSheet sheet=book.createSheet("Data");
		
		XSSFRow row1=sheet.createRow(0);
		row1.createCell(0).setCellValue("Java");
		row1.createCell(1).setCellValue("IDE");
		XSSFRow row2=sheet.createRow(1);
		row2.createCell(0).setCellValue("Pyton");
		row2.createCell(1).setCellValue("3");
		book.write(file);
		book.close();
		file.close();
		System.out.println("File create");
		

	}

}
