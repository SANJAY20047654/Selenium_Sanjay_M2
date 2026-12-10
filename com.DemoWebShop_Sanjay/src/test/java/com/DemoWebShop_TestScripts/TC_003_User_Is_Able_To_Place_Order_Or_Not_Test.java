package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import com.DemoWebShop_POM.Book_Page;
import com.DemoWebShop_POM.Checkout_page;
import com.DemoWebShop_POM.shoppingcart_page;

import Utility.BaseTest;

public class TC_003_User_Is_Able_To_Place_Order_Or_Not_Test extends BaseTest
{
  @Test
  public void placeOrder() throws IOException
  {
	  homePage.getSearchtextfield().sendKeys(fileutil.readdatafrompropertyFile("productName"));
	  homePage.getSearchButton().click();
	  
	  Book_Page bookPage = new Book_Page(driver);
	  webDriverUtil.javaScriptClick(driver, bookPage.getAddtocartButton());
	  bookPage.getShoppingcartButton().click();
	  
	  shoppingcart_page cartPage = new shoppingcart_page(driver);
	  cartPage.getAgreecheckboxradiobutton().click();
	  cartPage.getCheckoutbutton().click();
	  
	  Checkout_page checkOutPage = new Checkout_page(driver);
	  checkOutPage.getContinuebutton().get(0).click();
	  checkOutPage.getContinuebutton().get(1).click();
	  checkOutPage.getContinuebutton().get(2).click();
	  checkOutPage.getContinuebutton().get(3).click();
	  checkOutPage.getContinuebutton().get(4).click();
	  checkOutPage.getConfirmbutton().click();
	  checkOutPage.getOrderdetailslink().click();
	  webDriverUtil.captureWebPageScreenshot(driver);
  }
}
