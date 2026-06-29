package WaitingPack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ExplicitylyWaitClass1 {
	public static WebDriver driver;
	
 @Test
  public void xpathcheck() throws InterruptedException {
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.xpath("//input[@tabindex = '1']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("cypress");
		
		WebElement L = new WebDriverWait(driver, Duration.ofSeconds(11)).until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']")));
				
		L.click();
		
  }
  

}
