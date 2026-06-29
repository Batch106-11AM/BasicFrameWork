package GroupsPack;

import org.testng.annotations.Test;

public class GroupClass1 {
  @Test (groups = "Reg")
  public void TC01Group1() {
	  System.out.println("Hai I am Test Case1 from Group1 - Regression");
  }
  
  @Test(groups = "ST")
  public void TC02Group1() {
	  System.out.println("Hai I am Test Case2 from Group1 - System");
  }
  
  @Test(groups = "UT")
  public void TC03Group1() {
	  System.out.println("Hai I am Test Case3 from Group1 - Unit");
  }
  
  @Test(groups = "UT")
  public void TC04Group1() {
	  System.out.println("Hai I am Test Case4 from Group1 - Unit");
  }
  
  @Test(groups = "UT")
  public void TC05Group1() {
	  System.out.println("Hai I am Test Case5 from Group1 - Unit");
  }
  
  @Test(groups = "ST")
  public void TC06Group1() {
	  System.out.println("Hai I am Test Case6 from Group1 - System");
  }
  
  @Test(groups = "Reg")
  public void TC07Group1() {
	  System.out.println("Hai I am Test Case7 from Group1 - Regression");
  }
  
  @Test(groups = "ST")
  public void TC08Group1() {
	  System.out.println("Hai I am Test Case8 from Group1 - System");
  }
  
  @Test(groups = "ST")
  public void TC09Group1() {
	  System.out.println("Hai I am Test Case9 from Group1 - System");
  }
  
  @Test(groups = "ST")
  public void TC10Group1() {
	  System.out.println("Hai I am Test Case10 from Group1 - System");
  }
  
  @Test(groups = "Reg")
  public void TC11Group1() {
	  System.out.println("Hai I am Test Case11 from Group1 - Regression");
  }
  
  @Test(groups = "ST")
  public void TC12Group1() {
	  System.out.println("Hai I am Test Case12 from Group1 - System");
  }
  
  @Test(groups = "Reg")
  public void TC13Group1() {
	  System.out.println("Hai I am Test Case13 from Group1 - Regression");
  }
  
}
