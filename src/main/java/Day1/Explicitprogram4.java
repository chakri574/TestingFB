package Day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Explicitprogram4 
{
 public static void main(String[] args)
 {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(100));
	driver.get("https://www.facebook.com/");
	WebElement prime = driver.findElement(By.xpath("//span/span[contains(text(),'Log in')]"));
	wait.until(ExpectedConditions.elementToBeClickable(prime));
//	prime.click();
	JavascriptExecutor jse = (JavascriptExecutor)driver;
	jse.executeScript("window.scrollBy(0,10000)");
	jse.executeScript("window.scrollBy(0,-10000)");
	jse.executeScript("arguments[0].click();", prime);
 }
 
}
