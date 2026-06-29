package AnnotationsPack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class Applicartion {
	public static WebDriver driver;   //static variable
	
  @BeforeMethod
  public void openbro() {
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	driver = new ChromeDriver();
		driver.manage().window().maximize();
  }
	
  @Test
  public void Login() {
	  driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		driver.findElement(By.name("Submit")).click();
  }
 

  @AfterClass
  public void afterClass() {
	 driver.quit();
  }

}
