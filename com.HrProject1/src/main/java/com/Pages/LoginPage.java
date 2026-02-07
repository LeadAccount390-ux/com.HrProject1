package com.Pages;

import com.Util.CommonUtils;
import com.Util.TestNGUtils;

public class LoginPage {
//======================variables=========================
	private String by_username="input[name='txtUserName']";
	private String by_password="input[name='txtPassord']";
	private String by_login="input[name='Submit']";
	private String by_welcomePage ="xpath=/html/body/div[3]/ul/li[1]";
	
	public void login() {
		try {
			CommonUtils.enterValue(getUsername(), "selenium");
			CommonUtils.enterValue(getPassword(), "selenium");
			CommonUtils.clickElement(getLogin());
			System.out.println("welcome to GitHub");
			
		}catch(Exception e) {
			
			TestNGUtils.assertFail(e.getMessage());
			
		}
	}
	
//=========================methods===========================21	
	public String  getUsername() {
		return by_username;
	}
		public String  getPassword() {
			return by_password;
		}
		
			public String  getLogin() {
				
				return by_login;
			}
			
				public String  welcomePage() {
					return by_welcomePage;
				}
	
	}


