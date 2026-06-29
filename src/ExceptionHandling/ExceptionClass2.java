package ExceptionHandling;

import org.testng.annotations.Test;

public class ExceptionClass2 {
  @Test
  public void calcualting() {
	  int r = 18;
	  int w = 0;
	  int z = 3;
	  
	  try
	  {
	  System.out.println("The Division of R and W is : " +(r/w));
	  }
	  catch(Exception y)
	  {
		  System.out.println("Please don't divide with ZERO");
	  }
	  System.out.println("The Addition of R and Z is : " +(r+z));
	  
  }
}
