package com.myfirstseleniumproject.testcases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.myfirstseleniumproject.pages.BaseTest;
import com.myfirstseleniumproject.pages.LoginPage;
import com.myfirstseleniumproject.utility.ReadExcelFile;

public class LoginTestDataDriven extends BaseTest {
	
String fileName=System.getProperty("user.dir")+"\\TestData\\TestInfo.xlsx";
	
	@Test(priority =1,dataProvider="LoginDataProvider")
	void verifyLogin(String userEmail,String userPwd) throws IOException 
	{
		LoginPage lp=new LoginPage(driver);
//		String email="21am1a0552@svrec.ac.in";
//		String pw="V@ni1525";
		lp.loginPortal(userEmail, userPwd);
		boolean status;
		
		 try
		    {
		        status = driver.findElement(By.linkText("Log out")).isDisplayed();
		    }
		    catch(Exception e)
		    {
		        status = false;
		    }
		
		if(status)
		{
			System.out.println("Test Passed");
			Assert.assertTrue(true);
			lp.logout();
		}
		else
		{
			captureScreenShot(driver,"VerifyLogin");
			Assert.assertTrue(false);
		}
	}
	
	@DataProvider(name="LoginDataProvider")
	public String[][] LoginDataProvider()
	{
		
		
		int ttlRows= ReadExcelFile.getRowCount(fileName, "LoginData");
		int ttlColumns= ReadExcelFile.getColCount(fileName, "LoginData");
		
		String data[][]= new String[ttlRows-1][ttlColumns];
		
		for(int i=1;i<ttlRows;i++)
		{
			for(int j=0;j<ttlColumns;j++)
			{
				data[i-1][j]=ReadExcelFile.getCellValue(fileName, "LoginData", i, j);
			}
		}
		return data;
	}

}
