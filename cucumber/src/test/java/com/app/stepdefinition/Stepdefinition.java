package com.app.stepdefinition;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdefinition {
	
	@Given("Login to URL {string}")
	public void login_to_url(String string) {
	  System.out.println(string);
	}

	@When("Enter the username {string}")
	public void enter_the_username(String User) {
	  System.out.println(User);
	}
	@When("Enter the passwrod {string}")
	public void enter_the_passwrod(String Pass) {
		System.out.println(Pass);
	   
	}
	@When("click the log in button")
	public void click_the_log_in_button() {
		System.out.println("Login");
	   
	}
	@Then("Validate the Home page")
	public void validate_the_home_page() {
		System.out.println("home Page");
	   
	}



	    



}
