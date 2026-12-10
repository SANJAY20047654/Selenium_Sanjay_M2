package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Book_Page {

	public Book_Page(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

	 @FindBy(xpath = "//input[@value='Add to cart']")
	 private WebElement addtocartButton;
	 
	 @FindBy(xpath = "//span[text()='Shopping cart']")
	 private WebElement ShoppingcartButton;

	 public WebElement getAddtocartButton() {
		 return addtocartButton;
	 }

	 public WebElement getShoppingcartButton() {
		 return ShoppingcartButton;
	 }
	 
}
