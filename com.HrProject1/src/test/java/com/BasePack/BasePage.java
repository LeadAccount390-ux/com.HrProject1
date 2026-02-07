package com.BasePack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.Util.CommonUtils;
import com.microsoft.playwright.Page;

public class BasePage {
 
  public Page page;
  
  @BeforeTest
  public void setup() throws InterruptedException {
	  CommonUtils.readpropertiesFile();
	  CommonUtils.startBrowser();
  }

  @AfterTest
  public void tearDown() {
	  //close playwright browser
	 page.close();
  }

}
