package SkipPack;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class Animals {
	@Test
	  public void cw() {
		  String name = "Cow";
		 Assert.assertEquals(name, "Cow");
	    System.out.println("Given Animal name is corret as : "+name);
		 
	  }
	  
	  @Test
	  public void gt() {
		  String name = "Goat";
		  Assert.assertEquals(name, "Goat");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void shp() {
		  String name = "Sheep";
		  Assert.assertEquals(name, "Sheep");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void ct() {
		  String name = "Cat";
		  Assert.assertEquals(name, "Cat");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void bff() {
		  String name = "Buffalo";
		  Assert.assertEquals(name, "Buffalo");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void zbr() {
		  String name = "Zebra";
		  Assert.assertEquals(name, "Zebra");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test (enabled = false)
	  public void ber() {
		  String name = "Bear";
		  Assert.assertEquals(name, "Bear");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void dnk() {
		  String name = "Donkey";
		  Assert.assertEquals(name, "Donkey");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void mnk() {
		  String name = "Monkey";
		  Assert.assertEquals(name, "Monkey");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void pnd() {
		  String name = "Panda";
		  Assert.assertEquals(name, "Panda");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void hrs() {
		  throw new SkipException("I don't want to run the Method with HRS name");
		 
	  }
	  
	  @Test
	  public void cht() {
		  String name = "Cheetha";
		  Assert.assertEquals(name, "Cheetha");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void at() {
		  String name = "Ant";
		  Assert.assertEquals(name, "Ant");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void lpd() {
		  String name = "Leopard";
		  Assert.assertEquals(name, "Leopard");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  
	  @Test
	  public void agecheck()
	  {
		  int age = 13;
		  if(age <= 18)
		  {
			  throw new SkipException("Candidate is NOT eligible for Vote");
		  }
	  }
	  @Test
	  public void rt() {
		  String name = "Rat";
		  Assert.assertEquals(name, "Rat");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  
	  @Test
	  public void bt() {
		  String name = "Bat";
		  Assert.assertEquals(name, "Bat");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void cml() {
		  String name = "Camel";
		 Assert.assertEquals(name, "Camel");
	    System.out.println("Given Animal name is corret as : "+name);
		 
	  }
	  
	  @Test
	  public void der() {
		  String name = "Deer";
		  Assert.assertEquals(name, "Deer");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void ele() {
		  String name = "Elephant";
		  Assert.assertEquals(name, "Elephant");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void tgr() {
		  String name = "Tiger";
		  Assert.assertEquals(name, "Tiger");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void crc() {
		  String name = "Crocodile";
		  Assert.assertEquals(name, "Crocodile");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void lin() {
		  String name = "Lion";
		  Assert.assertEquals(name, "Lion");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void fx() {
		  String name = "Fox";
		  Assert.assertEquals(name, "Fox");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void grf() {
		  String name = "Giraffe";
		  Assert.assertEquals(name, "Giraffe");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void wlf() {
		  String name = "Wolf";
		  Assert.assertEquals(name, "Wolf");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void dg() {
		  String name = "Dog";
		  Assert.assertEquals(name, "Dog");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void kgr() {
		  String name = "Kangraoo";
		  Assert.assertEquals(name, "Kangraoo");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void rbt() {
		  String name = "Rabbit";
		  Assert.assertEquals(name, "Rabbit");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void hn() {
		  String name = "Hen";
		  Assert.assertEquals(name, "Hen");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void dck() {
		  String name = "Duck";
		 Assert.assertEquals(name, "Duck");
	    System.out.println("Given Animal name is corret as : "+name);
		 
	  }
	  
	  @Test
	  public void swn() {
		  String name = "Swan";
		  Assert.assertEquals(name, "Swan");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void Egl() {
		  String name = "Eagel";
		  Assert.assertEquals(name, "Eagel");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void pek() {
		  String name = "Peacock";
		  Assert.assertEquals(name, "Peacock");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void prt() {
		  String name = "Parrot";
		  Assert.assertEquals(name, "Parrot");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void spr() {
		  String name = "Sparrow";
		  Assert.assertEquals(name, "Sparrow");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void pgn() {
		  String name = "Penguin";
		  Assert.assertEquals(name, "Penguin");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void ost() {
		  String name = "Ostrich";
		  Assert.assertEquals(name, "Ostrich");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void crw() {
		  String name = "Crow";
		  Assert.assertEquals(name, "Crow");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void humbrd() {
		  String name = "HummingBird";
		  Assert.assertEquals(name, "HummingBird");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void kingfhr() {
		  String name = "Kingfisher";
		  Assert.assertEquals(name, "Kingfisher");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void ol() {
		  String name = "Owl";
		  Assert.assertEquals(name, "Owl");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void kiw() {
		  String name = "Kiwi";
		  Assert.assertEquals(name, "Kiwi");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
	  
	  @Test
	  public void slth() {
		  String name = "Sloth";
		  Assert.assertEquals(name, "Sloth");
		    System.out.println("Given Animal name is corret as : "+name);
	  }
}
