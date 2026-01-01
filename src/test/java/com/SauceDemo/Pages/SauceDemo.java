package com.SauceDemo.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SauceDemo {
	WebDriver driver;
	public  SauceDemo(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(id = "user-name")
	WebElement email;
	
	@FindBy(id = "password")
	WebElement password;
	
	@FindBy(xpath = "//input[@id='login-button']")
	WebElement loginbtn;
	
	public void login_SwagLabs(String uname,String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}
}
