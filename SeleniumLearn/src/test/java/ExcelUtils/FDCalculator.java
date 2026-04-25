package ExcelUtils;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		String filePath=System.getProperty("N:\\Eclipse\\SeleniumLearn\\TestData\\CalRas.xlsx");
		int rows=ExcelPack.getRowCount(filePath,"Sheet1");
		
		for(int i=1;i<=rows;i++)
		{
			//1) read data from excel
			String pric=ExcelPack.getCellData(filePath,"Sheet1",i, 0);
			String rateOfInterest=ExcelPack.getCellData(filePath,"Sheet1",i, 1);
			String pri1=ExcelPack.getCellData(filePath,"Sheet1",i, 2);
			String pri2=ExcelPack.getCellData(filePath,"Sheet1",i, 3);
			String Freq=ExcelPack.getCellData(filePath,"Sheet1",i, 4);
			String ExpectedValue=ExcelPack.getCellData(filePath, "Sheet1", i, 5);
			
			//Pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(pric);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys("rateOfInterest");
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys("pri1");
			Select periodDrop=new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			periodDrop.selectByVisibleText(pri2);
			Select FreqencyDrop=new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			FreqencyDrop.selectByVisibleText(Freq);
			driver.findElement(By.xpath("//img[@src='https://images.moneycontrol.com/images/mf_revamp/btn_calcutate.gif']")).click();
			
			//validate
			String AcutalValue=driver.findElement(By.xpath("//span[@class='gL_27']//strong")).getText();
			if(Double.parseDouble(ExpectedValue)==Double.parseDouble(AcutalValue))
			
			{
				System.out.println("Test Pass");
				ExcelPack.getCellData(filePath, "Sheet1", i, 4,"Pass");
				ExcelPack.FillGreenColor(filePath, "Sheet1", i, 4);
				
			}
			else
			{
				System.out.println("Test Fail");
				ExcelPack.getCellData(filePath, "Sheet1", i, 4,"Fail");
				ExcelPack.FillRedColor(filePath, "Sheet1", i, 4);
			}
			Thread.sleep(3000);
			
			driver.findElement(By.xpath("//img[@class='PL5']")).click();
			
		}
		driver.quit();
	}

}

