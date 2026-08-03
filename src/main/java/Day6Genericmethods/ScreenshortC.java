package Day6Genericmethods;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import Day4Baseclass.loginBC;

public class ScreenshortC extends loginBC
{
  public static String capture_scrrenshort() throws IOException
  {
	  TakesScreenshot ts = (TakesScreenshot)driver;
	  File src= ts.getScreenshotAs(OutputType.FILE);
	  File des = new File("C:\\Users\\mokak\\OneDrive\\Pictures\\Screenshots"+ System.currentTimeMillis() +".png");
	  FileUtils.copyFile(src, des);
	  return des.getAbsolutePath();
  }
}
