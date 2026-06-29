package ScreenShotPack;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class ScreenshotClass4 {
	static WebDriver driver;
  @Test
  public void MySCreenShot() throws IOException, InterruptedException {
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	 driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		//screenshot1
		
		proof("HomePage");
		
		driver.findElement(By.xpath("//input[@tabindex = '1']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("cypress");
		//screenshot2
		
		Thread.sleep(2000);
		proof("UsernamePassword");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		//screenshot3
		proof("AfterLogin");
  }
  
  public void proof(String h) throws IOException
  {
	  	File S1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File T1 = new File("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\TestData\\"+ h+ ".jpg");
		FileHandler.copy(S1, T1);
		
  }
}
