package ExceptionHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ExceptionClass6 {
  @Test
  public void calcualting() {
	  int age = 16;
	
	  if(age < 18)
	  {
		  throw new Error("Person is not eligble for cricket");
	  }
	  else
	  {
		  System.out.println("Shortlisted on cricket");
	  }
	  
  }
}
