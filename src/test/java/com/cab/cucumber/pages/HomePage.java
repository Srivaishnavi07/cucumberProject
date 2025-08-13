package com.cab.cucumber.pages;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.cab.cucumber.utils.Reports;

public class HomePage extends BasePage{
	
	private static final Logger log=LogManager.getLogger(HomePage.class);
	
	//WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
	
	@FindBy(xpath = "//a[text() = 'Home']") WebElement home;
	@FindBy(xpath="//a[text()='About']") WebElement about;
	@FindBy(xpath="//a[text()='Services']") public WebElement service;
	@FindBy(xpath="//a[text()='Booking']") WebElement booking;
	@FindBy(xpath="//a[text()='Contact']") WebElement contact;
	
	public HomePage(WebDriver driver, ExtentTest test) {
		super(driver, test);
	}
	public boolean clickService() {
		try {
		//service.click();
		
		WebElement a=wait.until(ExpectedConditions.elementToBeClickable(service));
		log.info("Clicking Services link");
		a.click();
		Reports.generateReport(driver, test, Status.PASS, "Service Link opened successfully");
		}catch(Exception e) {
			log.error("Clicking link could not be clicked");
			Reports.generateReport(driver, test, Status.FAIL, "Service Not able to open Link");
			return false;
		}
		return true;
	}
	public boolean clickBooking() {
		try {
				
			WebElement a=wait.until(ExpectedConditions.elementToBeClickable(booking));
			log.info("Clicking Booking link");
			a.click();
			Reports.generateReport(driver, test, Status.PASS, "Booking Link opened successfully");
			}catch(Exception e) {
				log.error("Booking link could not be clicked");
				Reports.generateReport(driver, test, Status.FAIL, "Booking Not able to open Link");
				return false;
			}
			return true;
	}
}