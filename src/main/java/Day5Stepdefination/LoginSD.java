package Day5Stepdefination;

import java.io.IOException;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;

import Day4Locatorpage.loginLC;
import Day6Genericmethods.ScreenshortC;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSD extends loginLC
{
	@Given("user should on login page")
   public static void user_should_on_loginpage()
   {
		browser_lanch();
   }
	
	@When("user enter valid username {string}")
	public static void user_enter_valid_username(String emailid)
	{
		enter_email(emailid);
	}
	
	@And("user enter invalid password {string}")
	public static void user_enter_invalid_password(String password)
	{
		enter_password(password);
	}
	
	@When("^user enter valid usernamemethod \"([^\"]*)\"$")
	public static void  userentersvalidusernameM(String username) throws IOException
	{
		enter_email(username);
		ExtentCucumberAdapter.addTestStepLog("entered the username   "+username);
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(ScreenshortC.capturescrrenshort(), "entered email");
	}
	
	@And("^user enter valid passwordmethod \"([^\"]*)\"$")
	public static void  userentersvalidpasswordM (String password) throws IOException
	{
		enter_password(password);
		ExtentCucumberAdapter.addTestStepLog("entered the username   "+password);
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(ScreenshortC.capturescrrenshort(), "entered password");
	}
	@And("user click on login")
	public static void user_click_on_login() throws InterruptedException
	{
		login_button();
		Thread.sleep(4000);
	}
	
	@Then("user can see error message password incorrect")
	public static void user_can_see_error_message_password()
	{
		String expectederror = "The password you've entered is incorrect.";
		System.out.print(errormessage_password());
		if(expectederror.equals(errormessage_password()))
		{
			System.out.print("---->pass");
		}
		else
		{
			System.out.print("---->fail");
		}
		
	}
	
	@And("user enter valid password {string}")
	public static void user_enter_valid_password(String password)
	{
		enter_password(password);
	}
	
	@Then("user can navigate to next page")
	public static void user_can_navigate_to_next_page()
	{
		homepage();
	}
	
	@When("user enter invalid username {string}")
	public static void user_enter_invalid_username(String emailid)
	{
		enter_email(emailid);
	}
	
	@Then("user can see error message email")
	public static void user_can_see_error_message_email()
	{
		String expectederroremail = "The email address or mobile number you entered isn't connected to an account. Find your account and log in.";
		System.out.print(errormessage_email());
		if(expectederroremail.equals(errormessage_email()))
		{
			System.out.print("---->pass");
		}
		else
		{
			System.out.print("---->fail");
		}
	}
	
}
