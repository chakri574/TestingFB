package Day4Locatorpage;

import org.openqa.selenium.By;

import Day4Baseclass.loginBC;

public class loginLC extends loginBC
{	
 public static By inputemail = By.name("email");
 public static By inputpass = By.name("pass");
 public static By button = By.xpath("//span/span[contains(text(),'Log in')]");
 public static By errormessagepassword = By.xpath("//span[contains(text(),\"The password you've entered is incorrect.\")]");
 public static By errormessageemali = By.xpath("//span[contains(text(),'The email address or mobile number you entere')]");
 
  public static void enter_email(String mail)
 {
	 driver.findElement(inputemail).sendKeys(mail);
 }
  public static void enter_password(String password)
  {
	  driver.findElement(inputpass).sendKeys(password);
  }
  public static void login_button()
  {
	  driver.findElement(button).click();
  } 
  public static String errormessage_password()
  {
	  return driver.findElement(errormessagepassword).getText();
  }
  public static void homepage()
  {
	  
  }
  public static String errormessage_email()
  {
	  return driver.findElement(errormessageemali).getText();
  }

}

