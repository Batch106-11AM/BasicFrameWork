package ScannerPack;

import java.util.Scanner;

import org.testng.annotations.Test;

public class ScanerData4 {
  @Test
  public void agecheck() {
	  Scanner R = new Scanner(System.in);
	  System.out.print("Enter the starting value to print next 100 numbers : ");
	  int firstvalue = R.nextInt();
	  
	  for(int k = firstvalue ; k <= firstvalue+100 ; k++)
	  {
		  System.out.println(k);
	  }
	
  }
  
}


