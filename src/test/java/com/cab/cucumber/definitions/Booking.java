package com.cab.cucumber.definitions;

import org.junit.Assert; 
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.cab.cucumber.hooks.Hooks;
import com.cab.cucumber.pages.BookingPage;
import com.cab.cucumber.pages.HomePage;
import com.cab.cucumber.utils.ExcelReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Booking {
	public WebDriver driver= Hooks.driver;
	public ExtentTest test=Hooks.test;
	
	String[] data=new String[10];
	public BookingPage book;
	public ExcelReader ex;
	public HomePage home;
	
	@Given("Navigate to booking page")
	public void navigate_to_booking_page() {
	   
	    home=new HomePage(driver, test);
	    Assert.assertTrue(home.clickBooking());
	}
	

	@When("Enter all the fields with valid input for {string}")
	public void enter_all_the_fields_with_valid_input(String Rows) throws Exception{
	    
	    book=new BookingPage(driver, test);
	    data= ExcelReader.readData(".\\src\\test\\java\\com\\cab\\cucumber\\config\\TestData.xlsx", "Sheet1", Rows);
	    Assert.assertTrue(book.enterName(data[0]));
	    Assert.assertTrue(book.enterPhone(data[1]));
	    Assert.assertTrue(book.enterMail(data[2]));
	    Assert.assertTrue(book.clickTripType(data[3]));
	    Assert.assertTrue(book.selectCab(data[4]));
	    Assert.assertTrue(book.selectCarType(data[5]));
	    Assert.assertTrue(book.sendDate(data[6]));
	    Assert.assertTrue(book.sendPickUpTime(data[7]));
	    Assert.assertTrue(book.selectPassNo(data[8]));
	    Assert.assertTrue(book.selectTripType(data[9]));
	    
	}

	@When("click the Book Now button")
	public void click_the_book_now_button() {
	   
		Assert.assertTrue(book.booknow());
	}

	@Then("verify the valid data")
	public void verify_the_valid_data() {
	 
		Assert.assertTrue(book.checkValidResult());
	}
	
	@When("Enter all the fields with invalid input for {string}")
	public void enter_all_the_fields_with_invalid_input(String Rows) throws Exception{
	    
		book=new BookingPage(driver, test);
	    data= ExcelReader.readData(".\\src\\test\\java\\com\\cab\\cucumber\\config\\TestData.xlsx", "Sheet3", Rows);
	    Assert.assertTrue(book.enterName(data[0]));
	    Assert.assertTrue(book.enterPhone(data[1]));
	    Assert.assertTrue(book.enterMail(data[2]));
	    Assert.assertTrue(book.clickTripType(data[3]));
	    Assert.assertTrue(book.selectCab(data[4]));
	    Assert.assertTrue(book.selectCarType(data[5]));
	    Assert.assertTrue(book.sendDate(data[6]));
	    Assert.assertTrue(book.sendPickUpTime(data[7]));
	    Assert.assertTrue(book.selectPassNo(data[8]));
	    Assert.assertTrue(book.selectTripType(data[9]));
	}

	@Then("verify the invalid data")
	public void verify_the_invalid_data() {
	    
		Assert.assertTrue(book.checkInvalidResult());
	}
	
	@When("click the Book Now button with empty fields")
	public void click_the_book_now_button_with_blank_data() {
	   
		book=new BookingPage(driver, test);
		Assert.assertTrue(book.booknow());
	}

	@Then("verify the empty fields")
	public void verify_blank_data() {
	    
	    Assert.assertTrue(book.checkBlankData());
	}


}
