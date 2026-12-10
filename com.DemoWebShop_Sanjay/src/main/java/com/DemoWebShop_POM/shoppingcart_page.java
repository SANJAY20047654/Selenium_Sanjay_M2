package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class shoppingcart_page {

	public shoppingcart_page(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "termsofservice")
	private WebElement agreecheckboxradiobutton;
	
	@FindBy(id = "checkout")
	private WebElement checkoutbutton;

	public WebElement getAgreecheckboxradiobutton() {
		return agreecheckboxradiobutton;
	}

	public WebElement getCheckoutbutton() {
		return checkoutbutton;
	}
	
	
}
