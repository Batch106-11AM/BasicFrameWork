package ExceptionHandling;

import org.testng.annotations.Test;

public class ExceptionClass1 {
  @Test
  public void calcualting() {
	  int r = 18;
	  int w = 0;
	  int z = 3;
	  
	  System.out.println("The Division of R and W is : " +(r/w));
	  System.out.println("The Addition of R and Z is : " +(r+z));
	  
  }
}
