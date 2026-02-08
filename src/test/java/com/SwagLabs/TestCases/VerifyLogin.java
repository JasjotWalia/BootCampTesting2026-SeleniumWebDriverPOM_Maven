/*
 * maven project using pom create test scripts for login page take screenshots
 * for login and logout push execute pom.xml through continue integration create
 * allure reports, html reports and test analyze results
 */


package com.SwagLabs.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import com.SwagLabs.Pages.LoginSwagLabs;

import utility.Helper;

public class VerifyLogin {

	public WebDriver driver;

	@Test
	public void checkValidUser() {
		driver = Helper.startBrowser("chrome", "https://www.saucedemo.com/");

		LoginSwagLabs loginPage = PageFactory.initElements(driver, LoginSwagLabs.class);
		loginPage.login_EasyCalc("standard_user", "secret_sauce");
	}
}

