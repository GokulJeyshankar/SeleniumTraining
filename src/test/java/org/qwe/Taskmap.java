package org.qwe;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Taskmap extends BaseClass {

	signinpojo S;

	@Given("To lunch the chrome broswer and maximise the window")
	public void to_lunch_the_chrome_broswer_and_maximise_the_window() {
		launchBrowser();
		windowMaximize();

	}

	@When("User has to hit the facebook url")
	public void user_has_to_hit_the_facebook_url() {
		launchUrl("https://en-gb.facebook.com");

	}

	@When("User has to pass the data {string} in email field")
	public void user_has_to_pass_the_data_seleniuminmakes_gmail_in_email_field(String emp) {
		S = new signinpojo();
		passText("selenium@gmail.com", S.getemail());

	}

	@When("User has to pass the data {string} in password field")
	public void  user_has_to_pass_the_data_inmakes_in_password_field(String pass) {
		S = new signinpojo();
		passText(pass, S.getpassword());

	}

	@When("User has to click login button")
	public void user_has_to_click_login_button() {
		S.getloginbutn();

	}

	@When("To check whether navigate to the home page or not")
	public void to_check_whether_navigate_to_the_home_page_or_not() {
		System.out.println("To check Your login credentials");

	}

	@Then("User has to close the browser")
	public void user_has_to_close_the_browser() {
		closeEntireBrowser();

	}

}
