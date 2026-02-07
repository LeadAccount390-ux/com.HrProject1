package com.Test1;

import org.testng.annotations.Test;

import com.BasePack.BasePage;
import com.Pages.LoginPage;
import com.Pages.PimPage;
import com.Util.CommonUtils;
import com.Util.TestNGUtils;


public class TestPimPage extends BasePage {
static LoginPage LoginPage = new LoginPage();
	
	PimPage pimpage = new PimPage();
@Test(description="verify weather the employee is added or not" , priority = 0)
	public static void addEmployeeThenVerify() {
	
	LoginPage.login();
	
	//validate welcome message
	TestNGUtils.assertTrue(CommonUtils.getElementText(LoginPage.welcomePage()),"Welcome selenium");
	
	System.out.println("login successful");

	}

}


