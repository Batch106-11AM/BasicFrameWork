package AdvancedXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TextwithClass1 {
	public static WebDriver driver;
	
 @Test
  public void xpathcheck() throws InterruptedException {
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.xpath("//input[starts-with(@name , 'txtU')]")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[starts-with(@type , 'pass')]")).sendKeys("cypress");
		driver.findElement(By.xpath("//input[starts-with(@value , 'Lo')]")).click();
		
		Thread.sleep(3000);
		
	System.out.println(driver.findElement(By.xpath("//li[text()='Welcome selenium']")).getText());	
		
  }
  

}
