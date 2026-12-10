package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewAddress_Page 
{

	public NewAddress_Page(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "Address_FirstName")
	private WebElement firstnameTextField;
	
	@FindBy(id = "Address_LastName")
	private WebElement lastnameTextField;
	
	@FindBy(id = "Address_Email")
	private WebElement EmailTextField;
	
	@FindBy(id = "Address_CountryId")
	private WebElement CountryIdTextField;
	
	@FindBy(id = "Address_City")
	private WebElement CityField;
	
	@FindBy(id = "Address_Address1")
	private WebElement Address1TextField;
	
	@FindBy(id = "Address_ZipPostalCode")
	private WebElement pincodeTextField;
	
	@FindBy(id = "Address_PhoneNumber")
	private WebElement phonenumberTextField;
	
	@FindBy(xpath = "//input[@value='Save']")
	private WebElement SaveButton;

	public WebElement getFirstnameTextField() {
		return firstnameTextField;
	}

	public WebElement getLastnameTextField() {
		return lastnameTextField;
	}

	public WebElement getEmailTextField() {
		return EmailTextField;
	}

	public WebElement getCountryIdTextField() {
		return CountryIdTextField;
	}

	public WebElement getCityField() {
		return CityField;
	}

	public WebElement getAddress1TextField() {
		return Address1TextField;
	}

	public WebElement getPincodeTextField() {
		return pincodeTextField;
	}

	public WebElement getPhonenumberTextField() {
		return phonenumberTextField;
	}

	public WebElement getSaveButton() {
		return SaveButton;
	}
	
	
	
}
