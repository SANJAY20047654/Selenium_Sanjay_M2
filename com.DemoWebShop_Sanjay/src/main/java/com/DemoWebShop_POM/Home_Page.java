package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {

	public Home_Page(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}
	
	 @FindBy(partialLinkText = "Log out")
	  private WebElement logoutButton;
	 
	 @FindBy(partialLinkText = "Addresses")
	  private WebElement AddresssButton;
	 
	 @FindBy(id = "small-searchterms")
	 private WebElement Searchtextfield;
	 
	 @FindBy(xpath = "//input[@value='Search']")
	 private WebElement searchButton;

	 public WebElement getSearchtextfield() {
		return Searchtextfield;
	}

	 public WebElement getSearchButton() {
		 return searchButton;
	 }

	 public WebElement getLogoutButton() {
		 return logoutButton;
	 }

	 public WebElement getAddresssButton() {
		 return AddresssButton;
	 }
	 
	  

}
