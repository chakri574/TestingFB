package Day2;

//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//
//public class Read_excel_sheet
//{
//  public static void main(String[] args) throws FileNotFoundException
//  {
//	String email_id = "";
//	String password = "";
//	String path = "";
////---------we need to pass parameter as path of drive:location	
//	FileInputStream fis = new FileInputStream(path);
//	//---------we need to pass parameter as fis object reference variable	
//  }
//}

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.*;

public class Read_excel_sheet {
    public static void main(String[] args) throws Exception {

        String emailid = "";
        String password = "";
        String path = "D:\\test data.xlsx";

        FileInputStream fs = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(fs);
        XSSFSheet sheet = workbook.getSheet("testdata1");

        DataFormatter df = new DataFormatter(); // to handle number/string cells

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(); // open once outside loop
        JavascriptExecutor js = (JavascriptExecutor) driver;

        int rows = sheet.getLastRowNum();
        for(int i=1; i<=rows; i++) {

            emailid = df.formatCellValue(sheet.getRow(i).getCell(0));
            password = df.formatCellValue(sheet.getRow(i).getCell(1));

            driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

            driver.findElement(By.xpath("//input[@name='name']")).sendKeys(emailid);
            driver.findElement(By.xpath("//input[@name='email']")).sendKeys(password);

            WebElement button = driver.findElement(By.xpath("//input[@type='submit']"));
            js.executeScript("arguments[0].scrollIntoView(true);", button);
            Thread.sleep(2000);
            js.executeScript("arguments[0].click();", button);

            String actualerror = driver.findElement(By.xpath("//h1[text()='Student Registration Form']")).getText();
            String expectederror = "Student Registration Form"; // you had 'Forms' - plural

            int cellCount = sheet.getRow(i).getLastCellNum();
            XSSFCell cell = sheet.getRow(i).createCell(cellCount);

            if(actualerror.equals(expectederror)) {
                cell.setCellValue("pass");
            } else {
                cell.setCellValue("fail");
            }
        }

        driver.quit(); // close browser once at end
        fs.close();

        FileOutputStream fout = new FileOutputStream(path);
        workbook.write(fout);
        workbook.close();
        fout.close();

        System.out.println("Test completed. Check excel for Pass/Fail");
    }
}