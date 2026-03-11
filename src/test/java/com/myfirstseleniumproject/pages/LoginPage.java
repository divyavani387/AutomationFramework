package com.myfirstseleniumproject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	//constructor
	public LoginPage(WebDriver lDriver)
	{
		this.driver=lDriver;
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy( partialLinkText =  "Log in")  WebElement loginclick;
	@FindBy(name = "Email") WebElement emailid;
	@FindBy(name = "Password") WebElement pw;
	@FindBy(xpath = "//input[@value='Log in']") WebElement loginbutton;
	@FindBy( partialLinkText =  "Log out")  WebElement logoutclick;
	
	
	
	public void loginPortal(String username, String password)
	{
		loginclick.click();
		emailid.sendKeys(username);
		pw.sendKeys(password);
		loginbutton.click();
	}
	
	public void logout() {
		logoutclick.click();
	}
	
}
