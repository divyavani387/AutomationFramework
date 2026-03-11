package com.myfirstseleniumproject.testcases;

import org.testng.annotations.Test;

import com.myfirstseleniumproject.pages.BaseTest;
import com.myfirstseleniumproject.pages.LoginPage;
import com.myfirstseleniumproject.pages.SearchPage;
import com.myfirstseleniumproject.utility.ReadExcelFile;

public class SearchTestCase extends BaseTest{
	
	String fileName=System.getProperty("user.dir")+"\\TestData\\TestInfo.xlsx";
	
	@Test(priority = 1)
	void searchItemTest()
	{
		LoginPage lp = new LoginPage(driver);
		String username=ReadExcelFile.getCellValue(fileName, "LoginData", 1, 0);
		String password=ReadExcelFile.getCellValue(fileName, "LoginData", 1, 1);
		
		System.out.println("Username: "+username);
	    System.out.println("Password: "+password);
	    
		lp.loginPortal(username, password);
		
		SearchPage sp = new SearchPage(driver);
		String item=ReadExcelFile.getCellValue(fileName, "SearchItem", 0, 0);
		
		System.out.println("Search Item: "+item);
		
		sp.searchItems(item);
	}

}
