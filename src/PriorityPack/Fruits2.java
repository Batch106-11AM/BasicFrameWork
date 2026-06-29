package PriorityPack;

import org.testng.annotations.Test;

public class Fruits2 {
  @Test (priority = 3)
  public void guava() {
	  System.out.println("Hai I am guava Method - 3");
  }
  
  @Test (priority = 5)
  public void Watermelon() {
	  System.out.println("Hai I am Watermelon Method - 5");
  }
  
  @Test (priority = 9)
  public void custardapple() {
	  System.out.println("Hai I am custardapple Method - 9");
  }
  
  @Test(priority = 15)
  public void Grapes() {
	  System.out.println("Hai I am Grapes Method - 15");
  }
  
  @Test(priority = 16)
  public void strawberry() {
	  System.out.println("Hai I am strawberry Method  - 16");
  }
  
  @Test(priority = -6)
  public void apple() {
	  System.out.println("Hai I am apple Method - -6");
  }
  
  @Test(priority = 19)
  public void mango() {
	  System.out.println("Hai I am mango Method - 19");
  }
  
  @Test(priority = 18)
  public void Lichi() {
	  System.out.println("Hai I am Lichi Method - 18");
  }
  
  @Test(priority = 26)
  public void sapota() {
	  System.out.println("Hai I am sapota Method - 26");
  }
  
  @Test(priority = 29)
  public void BlackGrapes() {
	  System.out.println("Hai I am BlackGrapes Method - 29");
  }
  
  @Test(priority = 32)
  public void JackFruit() {
	  System.out.println("Hai I am JackFruit Method - 32");
  }
  
  @Test(priority = 34)
  public void orange() {
	  System.out.println("Hai I am orange Method - 34");
  }
  
  @Test(priority = 36)
  public void BlueBerry() {
	  System.out.println("Hai I am BlueBerry Method - 36");
  }
  
}
