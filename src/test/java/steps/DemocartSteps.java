package steps;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;

import base.Base;
import cleartrippom.DemocartProductadd;
import cleartrippom.Democartlogin;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DemocartSteps {
	WebDriver d;
	Democartlogin dl;
	DemocartProductadd dpa;
	@Given("I goto opencart homepage")
	public void i_goto_opencart_homepage() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		Base.gd();
		d=Base.d;
		d.get("https://demowebshop.tricentis.com/");
		dl=new Democartlogin(d);
		dpa=new DemocartProductadd(d);
	}

	@When("I navigate to my account and go to login")
	public void i_navigate_to_my_account_and_go_to_login() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		dl.pageLogin();
		
	}

	@When("I enter valid credentials")
	public void i_enter_valid_credentials() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		dl.loginEmail("user0070@gmail.com");
		dl.loginPass("User@123");
		dl.loginRemember();
		dl.loginBtn();
	}

	@Then("I check for my account page Heading")
	public void i_check_for_my_account_page_heading() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
		dl.loginVer();
	}
	
	
	//module change
	@Given("Open OpenCart homepage")
	public void open_open_cart_homepage() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		d=Base.d;
		dpa=new DemocartProductadd(d);
	}

	@When("Search for product “laptop” in the search bar")
	public void search_for_product_lap_top_in_the_search_bar() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		dpa.gtSearch("laptop");
	}

	@When("Click search")
	public void click_search() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		dpa.btnSearch();
	}

	@Then("Verify product results contain “laptop”")
	public void verify_product_results_contain_lap_top() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		dpa.searchVeri("laptop");
	}
	
	//module change
	
	@Given("Open OpenCart homepage second time")
	public void open_open_cart_homepage_second_time() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		d=Base.d;
		dpa=new DemocartProductadd(d);
	}

	@When("Search for “music”")
	public void search_for_m_usic() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		dpa.gtSearch("music");
		dpa.btnSearch();
	}

	@When("Click “Add to Cart” button for music")
	public void click_add_to_cart_button_for_m_usic() {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		dpa.atcBtn();
	}
	
	@Then("Verify success message appears {string}")
	public void verify_success_message_appears(String expectedMsg) {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		String actualMsg = dpa.successMsg();
	    System.out.println("Actual message: " + actualMsg);
	    assertTrue(actualMsg.contains(expectedMsg));
	}

}
