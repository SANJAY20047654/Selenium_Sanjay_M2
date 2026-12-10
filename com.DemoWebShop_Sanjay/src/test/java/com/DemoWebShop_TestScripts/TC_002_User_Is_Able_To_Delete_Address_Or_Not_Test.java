package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import com.DemoWebShop_POM.Addresses_Page;

import Utility.BaseTest;

public class TC_002_User_Is_Able_To_Delete_Address_Or_Not_Test extends BaseTest
{
   @Test
   public void deleteAddress() throws InterruptedException, IOException
   {
	   webDriverUtil.javaScriptClick(driver, homePage.getAddresssButton());
	   
	   Addresses_Page addressesPage = new Addresses_Page(driver);
	   addressesPage.getDeleteButton().get(0).click();
	   
	   webDriverUtil.javaScriptConfirmPopup(driver);
	   Thread.sleep(3000);
	   driver.navigate().refresh();
	   
	   webDriverUtil.captureWebPageScreenshot(driver);
	   
	   
   }
}
