package Day5Stepdefination;

import Day4Locatorpage.loginLC;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSD extends loginLC
{
	@Given("user should on login page")
   public static void user_on_login_page()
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
