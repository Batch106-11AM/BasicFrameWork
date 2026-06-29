package WorkingwithExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class WritingExcel2 {
  @Test
  public void exceldata() throws IOException {
	  
	  FileInputStream fis = new FileInputStream("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\UserData\\EmployeeData.xlsx");
	  
	  XSSFWorkbook wb = new XSSFWorkbook(fis);
	  XSSFSheet sht = wb.getSheet("Wipro");
	  
	  XSSFRow r0 = sht.createRow(0);
	  XSSFCell r0c0 = r0.createCell(0);
	  
	  r0c0.setCellValue("Pratice Program");
	  
	  XSSFRow r12 = sht.createRow(12);
	  XSSFCell r12c4 = r12.createCell(4);
	  
	  r12c4.setCellValue("Rainbow");

	  FileOutputStream fos = new FileOutputStream("C:\\\\My Personal\\\\Batches\\\\Batch106_11AM_Automation\\\\SeleniumSoftwares\\\\UserData\\\\EmployeeData.xlsx");
	  
	  wb.write(fos);
	  
	  
	  
	  
	  
	  
	  
	  
	  
	 
	  
  }
}
