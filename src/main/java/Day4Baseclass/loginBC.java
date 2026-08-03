package Day4Baseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import Day4Locatorpage.loginLC;
import io.github.bonigarcia.wdm.WebDriverManager;

public class loginBC
{
  public static String browser = "chrome";  
  public static String url = "https://www.facebook.com/";
  public static WebDriver driver;
  
  public static void main(String[] args) throws InterruptedException
  {
	Thread.sleep(3000);
	browser_lanch();
	loginLC.enter_email("username");
	loginLC.enter_password("password");
	loginLC.login_button();
	Thread.sleep(3000);
  }
  
  public static void browser_lanch()
  {
	  switch(browser)
	  {
	   case "chrome":
		  WebDriverManager.chromedriver().setup();
		  driver = new ChromeDriver();
		  driver.get(url);
		  break;
		  
	   case "IE":
		   WebDriverManager.iedriver().setup();
		   driver = new InternetExplorerDriver();
		   driver.get(url);
		   break;
		   
	   case "firefox":
		   WebDriverManager.firefoxdriver().setup();
		   driver = new FirefoxDriver();
		   driver.get(url);
		   break;
		   
	   case "edge":
		   WebDriverManager.edgedriver().setup();
		   driver = new EdgeDriver();
		   driver.get(url);
		   break;
	  }
  }
  public static void browser_close()
  {
	  driver.close();
  }
}
