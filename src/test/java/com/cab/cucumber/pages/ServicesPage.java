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

public class ServicesPage extends BasePage {
	
	private static final Logger log=LogManager.getLogger(ServicesPage.class);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	@FindBy(xpath = "//a[text()= 'Mini']")
	WebElement mini;
	@FindBy(xpath = "//a[text()= 'Micro']")
	WebElement micro;
	@FindBy(xpath = "//a[text()= 'Suv']")
	WebElement Suv;
	@FindBy(xpath = "//a[text()= 'Sedan']")
	WebElement sedan;

	public ServicesPage(WebDriver driver, ExtentTest test) {
		super(driver, test);
	}

	public boolean click(String type) {
		try {
			if (type.equals("mini")) {
				WebElement a = wait.until(ExpectedConditions.elementToBeClickable(mini));
				log.info("Clicking Mini button");
				a.click();
			} else if (type.equals("micro")) {
				WebElement a = wait.until(ExpectedConditions.elementToBeClickable(micro));
				log.info("Clicking Micro button");
				a.click();
			} else if (type.equals("Suv")) {
				WebElement a = wait.until(ExpectedConditions.elementToBeClickable(Suv));
				log.info("Clicking Suv button");
				a.click();
			} else if (type.equals("sedan")) {
				WebElement a = wait.until(ExpectedConditions.elementToBeClickable(sedan));
				log.info("Clicking Sedan button");
				a.click();
			}
			Reports.generateReport(driver, test, Status.PASS, type + " link clicked successfully");
		} catch (Exception e) {
			log.error("Link could not be clicked");
			Reports.generateReport(driver, test, Status.FAIL, type + " link not opening");
			return false;
		}
		return true;
	}
}
