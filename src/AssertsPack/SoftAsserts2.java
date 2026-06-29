package AssertsPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsserts2 {
	public static WebDriver driver;
	
 @Test
  public void xpathcheck() throws InterruptedException {
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.xpath("//input[@tabindex = '1']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("cypress");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		Thread.sleep(5000);
		SoftAssert SA = new SoftAssert();
		
		
		SA.assertEquals(driver.getTitle(), "Orange HRM");  //soft assertion  --> program has to capture the failed reason and move forward
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		
		Thread.sleep(2000);
				
		
		driver.quit();
		
		SA.assertAll();
		
		
		
  }
  

}
