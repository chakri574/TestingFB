package Day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class implictprogram3 
{
 public static void main(String[] args)
 {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.amazon.com/");
	driver.manage().window().maximize();
	WebElement imgclick = driver.findElement(By.xpath("//img[@alt=\"Action figures\"]"));
//-----> 2 ways we can do on clicking either click() or JavascriptExecutor
//	imgclick.click(); 
    JavascriptExecutor jse = (JavascriptExecutor) driver;
    jse.executeScript("window.scrollBy(0,10000)");
    jse.executeScript("arguments[0].scrollIntoView(true);", imgclick);
    jse.executeScript("arguments[0].click();", imgclick);
	driver.close();
 }
}
