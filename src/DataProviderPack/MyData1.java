package DataProviderPack;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class MyData1 {
  @Test(dataProvider = "parrot")
  public void TestCase(String n, String s) {
	  System.out.println(n);
	  System.out.println(s);
	  
  }

    
  @DataProvider
  public String[][] parrot() {
	  
	  String[][] A = new String[2][2];
	  
	  A[0][0] = "ZeroZero";
	  A[0][1] = "Zerone";
	  A[1][0] = "OneZero";
	  A[1][1] = "OneOne";
	  return A;
	    
  }
  
  
  
}
