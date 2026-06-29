package ParallelPack;

import org.testng.annotations.Test;

public class ParallelClass2 {
	
	
  @Test
  public void Add() throws InterruptedException {
	  System.out.println("Add method running track : " +Thread.currentThread().getId());
	  int h = 15;
	  int m = 5;
	  Thread.sleep(4000);
	  System.out.println("The Sum of H and M is : " +(h+m));
  }
  
  @Test
  public void Div() throws InterruptedException {
	  System.out.println("Div method running track : " +Thread.currentThread().getId());
	  int a = 15;
	  int b = 5;
	  Thread.sleep(7000);
	  System.out.println("The Division of H and M is : " +(a/b));
  }
  
  @Test
  public void Mul() throws InterruptedException {
	  System.out.println("Mul method running track : " +Thread.currentThread().getId());
	  int p = 15;
	  int q = 5;
	  Thread.sleep(3000);
	  System.out.println("The Mutliplication of P and Q is : " +(p*q));
  }
}
