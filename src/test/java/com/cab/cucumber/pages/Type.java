package com.cab.cucumber.pages;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.cab.cucumber.utils.Reports;

public class Type extends BasePage {

	public Type(WebDriver driver, ExtentTest test) {
		super(driver, test);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//h1[normalize-space() = 'Mini Cars']")
	WebElement mini;
	@FindBy(xpath = "//h1[normalize-space() = 'Micro Cars']")
	WebElement micro;
	@FindBy(xpath = "//h1[normalize-space() = 'Suv Cars']")
	WebElement Suv;
	@FindBy(xpath = "//h1[normalize-space() = 'Sedan Cars']")
	WebElement sedan;

	public boolean typeDetails(String type, String data) {
		try {
			String originalTab = driver.getWindowHandle();
			Set<String> allTabs = driver.getWindowHandles();
			for (String tab : allTabs) {
				if (!tab.equals(originalTab)) {
					driver.switchTo().window(tab);
					break;
				}
			}
			if (type.equals("mini")) {
				if (data.equals(mini.getText())) {
					Reports.generateReport(driver, test, Status.PASS, "Mini details are verified");
					return true;
				} else {
					Reports.generateReport(driver, test, Status.FAIL, "Mini details are not verified");
					return false;
				}
			}

			else if (type.equals("micro")) {
				if (data.equals(micro.getText())) {
					Reports.generateReport(driver, test, Status.PASS, "Micro details are verified");
					return true;
				} else {
					Reports.generateReport(driver, test, Status.FAIL, "Micro details are not verified");
					return false;
				}
			} else if (type.equals("Suv")) {
				if (data.equals(Suv.getText())) {
					Reports.generateReport(driver, test, Status.PASS, "Suv details are verified");
					return true;
				} else {
					Reports.generateReport(driver, test, Status.FAIL, "Suv details are not verified");
					return false;
				}
			} else if (type.equals("sedan")) {
				if (data.equals(sedan.getText())) {
					Reports.generateReport(driver, test, Status.PASS, "Suv details are verified");
					return true;
				} else {
					Reports.generateReport(driver, test, Status.FAIL, "Suv details are not verified");
					return false;
				}

			}
		} catch (Exception e) {
			Reports.generateReport(driver, test, Status.FAIL, "Element details could not be found");
			return false;
		}
		return false;
	}
}
