package com.tests;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class NewTest3 {
	Page  driver ;
  @Test
  public void verifyWelcomePage() {
	  driver.navigate("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	  //-----------------------------------operation code
	  //get the current page title of webpage
	  String title= driver.title();
	  System.out.println("title of the webpage : "+title);//OrangeHRM  - New Level Of Management
	  //-------------------------------------verification code
	  //Assert.assertEquals(title,"OrangeHRM - New Level of HR Management");
	  if(title.equals("OrangeHRM  - New Level Of Management"))
	  {
		 System.out.println("title verified successfully"); 
	  }else
	  {
			 System.out.println("title not verified successfully"); 
 
	  }
	  
	  //identifying username and enter username
	 driver.locator("[name='txtUserName']").fill("selenium");
	  //identifying password and enter password
	 driver.locator("[name='txtPassword']").fill("selenium");
	 //identify login and click on login
	 driver.locator("[name='Submit']").click();
	 //identify text
	 String text= driver.locator("xpath=/html/body/div[3]/ul/li[1]").textContent();
	 System.out.println("Welcome selenium");
	 //-------------------------------------------verification code
	 if(text.equals("Welcome selenium"))
	 {
		  System.out.println("welcome page verified successfully"); 
	 }else
	 {
		  System.out.println("welcome page not verified successfully"); 
	 }
	 //logout
	 driver.locator("xpath=/html/body/div[3]/ul/li[3]/a").click();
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
