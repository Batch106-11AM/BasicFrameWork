package WorkingwithExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class oldReadingExcel1 {
  @Test
  public void exceldata() throws IOException {
	  
	  FileInputStream f = new FileInputStream("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\UserData\\EmployeeDataOld.xls");
	  
	  HSSFWorkbook wb = new HSSFWorkbook(f);
	  HSSFSheet sht = wb.getSheet("Cognizant");
	  
	  int t =  sht.getLastRowNum();
	  System.out.println("The Number of Elements in the Excel is : " +(t+1));
	  
	  for(int r = 0 ; r <= sht.getLastRowNum(); r++)
	  {
	 String H =  sht.getRow(r).getCell(0).getStringCellValue();
	 System.out.println(H);
	  }
	  
	 
	  
  }
}
