package AnnotationsPack;

import org.testng.annotations.Test;

public class Check {
  @Test
  public void M1() {
	  System.out.println("Hai I am M1 Method");
	  M2();
  }
  
 
  public void M2() {
	  System.out.println("Hai I am M2 Method");
  }
}
