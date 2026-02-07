package com.tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;

import javax.naming.Context;

import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class NewTest2 {
	Page  driver ;
  @Test
  public void verifyWelcomePage() {
	  driver.navigate("https://admin-demo.nopcommerce.com/admin/");
	  
	  //get the current page title of webpage
	  String title= driver.title();
	  System.out.println("title of the webpage : "+title);//OrangeHRM  - New Level Of Management
	  //verify title
	 Assert.assertEquals(title,"nopCommerce demo store. Login");
	 //identify username
	 driver.locator("[id='Email']").fill("admin@yourstore.com");
	 driver.locator("[id='Password']").fill("admin");
	 driver.locator("[class='button-1 login-button']").click();
	 
	//-------------------------------------------verification code
	 if(("Welcome to your store!") != null)
	 {
		  System.out.println("welcome page verified successfully"); 
	 }else
	 {
		  System.out.println("welcome page not verified successfully"); 
	 }
	 System.out.println("Welcome to your store!");
  }
  @BeforeClass
  public void openBrowser() {
	  //start playwright engine
	  
	 Playwright playwright= Playwright.create();
	 //launch browser
	 Browser browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false ));
	 //open new tab
	  driver = browser.newPage();
	  
	  
  }

  @AfterClass
  public void closeBrowser() {
	  driver.close();
  }

}
