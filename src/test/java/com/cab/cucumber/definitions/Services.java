package com.cab.cucumber.definitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.cab.cucumber.hooks.Hooks;
import com.cab.cucumber.pages.HomePage;
import com.cab.cucumber.pages.ServicesPage;

import com.cab.cucumber.pages.Type;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Services {

	public WebDriver driver = Hooks.driver;
	public ExtentTest test = Hooks.test;
	public HomePage obj;
	public ServicesPage serviceObj;

	public Type typeObj;

	@Given("Navigate to services page")
	public void navigate_to_services_page() {
		
		obj = new HomePage(driver, test);
		Assert.assertTrue(obj.clickService());

	}

	@When("click on {string} service link")
	public void click_on_mini_service_link(String type) {
		
		serviceObj = new ServicesPage(driver, test);
		serviceObj.click(type);

	}

	@Then("verify image and details {string} {string}")
	public void verify_image_and_details_mini(String type, String details) {
		
		typeObj=new Type(driver, test);
		Assert.assertTrue(typeObj.typeDetails(type, details));
		
	}
	
}
