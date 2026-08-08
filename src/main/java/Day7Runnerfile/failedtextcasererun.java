package Day7Runnerfile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"@target/storedfailedtestcasedata.txt"},// path of feature
		
        glue =     {"Day5Stepdefination"},//path of stepdefinations
        
		 plugin =    { "pretty","html:target/cucumber-reports",
				 
        		 "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        		 
        		 "rerun:target/storedfailedtestcasedata.txt"
        		
        		 },
	tags="@SIT",
 monochrome = true //true if terminal output should be without colours.
)
public class failedtextcasererun extends  AbstractTestNGCucumberTests
{

}
