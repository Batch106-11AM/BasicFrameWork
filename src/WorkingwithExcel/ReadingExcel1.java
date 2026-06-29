package WorkingwithExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadingExcel1 {
  @Test
  public void exceldata() throws IOException {
	  
	  FileInputStream f = new FileInputStream("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\UserData\\EmployeeData.xlsx");
	  
	  XSSFWorkbook wb = new XSSFWorkbook(f);
	  XSSFSheet sht = wb.getSheet("Cognizant");
	 String H =  sht.getRow(0).getCell(0).getStringCellValue();
	 System.out.println(H);
	  
  }
}
