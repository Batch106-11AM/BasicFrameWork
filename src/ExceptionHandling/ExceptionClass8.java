package ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ExceptionClass8 {
  @Test
  public void calcualting() throws InterruptedException, FileNotFoundException {
	  
	  try
	  {
	  int A[] = new int[13];
	  System.out.println("The length oof the Array is : " +A[13]);
	  }
	  catch(Exception k)
	  {
		  	System.out.println("length is invalid");
	  }
	  
	  
	 
	 
  }
}
