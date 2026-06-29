package ScannerPack;

import java.util.Scanner;

import org.testng.annotations.Test;

public class ScanerData2 {
  @Test
  public void agecheck() {
	  
	  Scanner T = new Scanner(System.in);  
	  int sonage = T.nextInt();
	  int fatherage = sonage + 27;
	  System.out.println("The Son age is : " +sonage);
	  System.out.println("The Father age is : " +fatherage);
     }
}
