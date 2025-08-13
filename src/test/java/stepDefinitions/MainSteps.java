package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MainSteps {

	// in step def we can send string value by enclosing in curly braces
	// in step def if we give (.+) this will be accepted for any data type
	// video 15 explains regex pattern well in selenium cucumber framework
	@Given("User is on NetBanking landing page")
	public void user_is_on_net_banking_landing_page() {
	   System.out.println("Game starts");
	}
	@When("user login into application")
	public void user_login_into_application() {
	   
	}
	@Then("Home page is displayed")
	public void home_page_is_displayed() {
	    
	}
	@Then("Cards are displayed")
	public void cards_are_displayed() {
	    
	}
}
