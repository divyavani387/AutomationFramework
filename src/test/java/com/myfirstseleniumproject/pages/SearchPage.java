package com.myfirstseleniumproject.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	
	WebDriver driver;
	
	//constructor
	public SearchPage(WebDriver lDriver) 
	{
		
		this.driver=lDriver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="small-searchterms") WebElement searchInput;
	
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[3]/form/input[2]") WebElement searchButton;
	
	public void searchItems(String item) 
	{
		searchInput.sendKeys(item);
		searchButton.click();
	}

}
