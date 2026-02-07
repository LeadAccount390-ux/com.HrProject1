package com.Test1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testNGAnnotation {
 
	  @BeforeSuite
	  public void beforeSuite() {
		  System.out.println("connecting to database");
		  }
	  @BeforeTest
	  public void beforeTest() {
		  System.out.println("beforeTest");
	  }
	  @BeforeClass
	  public void beforeClass() {
		  System.out.println("beforeClass");
	  }
	  @BeforeMethod
	  public void beforeMethod() {
		  System.out.println("beforeMethod");
	  }

  @Test
  public void TestCaseOne() {
	  System.out.println("Testcase One");

  }
  @Test
  public void TestCaseTwo() {
	  System.out.println("Testcase Two");

  }
 
 
  @AfterMethod
  public void afterMethod() {
	  System.out.println("afterMethod");
  }

 

  @AfterClass
  public void afterClass() {
	  System.out.println("afterClass");
  }

 

  @AfterTest
  public void afterTest() {
	  System.out.println("afterTest");
  }


  @AfterSuite
  public void afterSuite() {
	  System.out.println("disconnecting to database");
  }

  
  }
