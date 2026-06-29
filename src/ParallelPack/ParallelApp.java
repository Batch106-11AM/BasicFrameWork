package ParallelPack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ParallelApp {
	public static WebDriver driver;
	
	  @Test
	  public void Google() throws InterruptedException
	  {
		  System.out.println("Google ---> "+Thread.currentThread().getId());
		  Thread.sleep(4000);
		  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
		  driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  
	      driver.get("https://www.google.com/");
	      driver.quit();
		
			
	  }
	  
	  
  @Test
  public void OrangeHRM() throws InterruptedException {
	  System.out.println("orangeHRM ---> "+Thread.currentThread().getId());
	  Thread.sleep(7000);
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		driver.findElement(By.name("Submit")).click();
		driver.quit();
  }
  

}
