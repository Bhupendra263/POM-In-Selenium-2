package com.SauceDemo.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.SauceDemo.Pages.SauceDemo;

import library.Reusability;
import utilities.Helper;

public class VerifyLogin {
	public WebDriver driver;
	@Test
	public void CheckValidUser() throws Exception {
		WebDriver driver = Helper.startBrowser("chrome", "https://www.saucedemo.com/");
		Reusability.capturedscreenshots(driver,"Step1. Login to SauceDemo Application");
		SauceDemo login_SauceDemo = PageFactory.initElements(driver,SauceDemo.class);
		login_SauceDemo.login_SwagLabs("student", "Password123w");
		
		Reusability.capturedscreenshots(driver,"Step2. Logout to SauceDemo Application");
		
	}
}
