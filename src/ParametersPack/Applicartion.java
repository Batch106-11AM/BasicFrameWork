package ParametersPack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;

public class Applicartion {
	public static WebDriver driver;   //static variable
	
  @Parameters({"Bro", "UN", "PWD"})
  @Test
  public void LaunchApp(String Bro, String UN, String PWD) {
	  
	  if(Bro.equals("E"))
	  {
	  System.setProperty("webdriver.edge.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\edgedriver\\msedgedriver.exe");
	  	driver = new EdgeDriver();
		driver.manage().window().maximize();
        driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	
		driver.findElement(By.name("txtUserName")).sendKeys(UN);
		driver.findElement(By.name("txtPassword")).sendKeys(PWD);
		driver.findElement(By.name("Submit")).click();
	  }
	  
	  if(Bro.equals("C"))
	  {
		  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
		  	driver = new ChromeDriver();
			driver.manage().window().maximize();
	        driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
			driver.findElement(By.name("txtUserName")).sendKeys(UN);
			driver.findElement(By.name("txtPassword")).sendKeys(PWD);
			driver.findElement(By.name("Submit")).click();
		  
	  }
  }
 
}
