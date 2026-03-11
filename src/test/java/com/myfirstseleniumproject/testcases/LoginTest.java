package com.myfirstseleniumproject.testcases;

import org.testng.annotations.Test;

import com.myfirstseleniumproject.pages.BaseTest;
import com.myfirstseleniumproject.pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	void verifyLogin() 
	{
		LoginPage lp=new LoginPage(driver);
		String email="21am1a0552@svrec.ac.in";
		String pw="V@ni1525";
		lp.loginPortal(email, pw);
	}

}
