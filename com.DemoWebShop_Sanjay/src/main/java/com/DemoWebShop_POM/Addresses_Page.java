package com.DemoWebShop_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addresses_Page {

	public Addresses_Page(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@value='Add new']")
	  private WebElement addnewButton;
	
	@FindBy(xpath = "//input[@value='Delete']")
	  private List<WebElement> deleteButton;

	public WebElement getAddnewButton() {
		return addnewButton;
	}

	public List<WebElement> getDeleteButton() {
		return deleteButton;
	}
	
	

	
	
	
}
