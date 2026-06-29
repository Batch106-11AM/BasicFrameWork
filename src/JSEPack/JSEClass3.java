package JSEPack;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JSEClass3 {
  @Test
  public void JSETestCase() throws InterruptedException {
	  
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://paytm.com/");
		
		Thread.sleep(3000);
		
		//((JavascriptExecutor)driver).executeScript("window.scrollBy(0, 3333)");
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();" , driver.findElement(By.xpath("//a[text()='Corporate Governance']")));
		
		Thread.sleep(3000);
		
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0, -100)");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='Corporate Governance']")).click();
  }
}
