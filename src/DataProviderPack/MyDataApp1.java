package DataProviderPack;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class MyDataApp1 {
  @Test(dataProvider = "parrot")
  public void TestCase(String n, String s) {
	  System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch106_11AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
	  	WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.name("txtUserName")).sendKeys(n);
		driver.findElement(By.name("txtPassword")).sendKeys(s);
		driver.findElement(By.name("Submit")).click();
		//driver.quit();
	  
  }

    
  @DataProvider
  public String[][] parrot() {
	  
	  String[][] A = new String[2][2];
	  
	  A[0][0] = "selenium";
	  A[0][1] = "cypress";
	  A[1][0] = "tree";
	  A[1][1] = "train";
	  return A;
	    
  }
  
  
  
}
