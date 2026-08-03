package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Clickingprogram2 
{
  public static void main(String[] args) throws InterruptedException
 {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		WebElement searchbar = driver.findElement(By.xpath("//input[@type=\"text\"]"));
		searchbar.click();
 }
}
