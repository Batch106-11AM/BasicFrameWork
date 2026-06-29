package ExceptionHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ExceptionClass4 {
  @Test
  public void calcualting() {
	  int r = 18;
	  int w = 0;
	  int z = 3;
	  
	 try
	 {
	  System.out.println("The Division of R and W is : " +(r/w));
	 }
	 catch(Exception e)
	 {
		 System.out.println("Please don't divide with zero");
	 }
	 System.out.println("The Addition of R and Z is : " +(r+z));
	  
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.xpath("//input[@tabindex = '1']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("cypress");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	  
  }
}
