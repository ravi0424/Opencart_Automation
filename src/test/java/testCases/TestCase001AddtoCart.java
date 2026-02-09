package testCases;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import org.testng.Assert;
import org.testng.annotations.Parameters;

import testBase.BasicSetup;
import PageObject.*;
import Utilities.DP;
public class TestCase001AddtoCart extends BasicSetup {
    @Parameters({"productName"})
    @Test
    public void addToCart(String productName) {
        try{
            homePage hp = new homePage(driver);
            hp.SearchAProduct(productName);
            hp.clickOnSearchButton();
             // Adding a short sleep to ensure search results are loaded
            ProductPage pp = new ProductPage(driver);
            String pname =pp.getProductName();
            pp.clickOnProduct();
            ImacPage ip= new ImacPage(driver);
            ip.clickaddToCart();
            String successMsg = ip.getSucessMsg();
            if(!successMsg.contains("Success: You have added")) Assert.fail("Success message not displayed as expected. Actual message: " + successMsg);
            ip.clickonShoppingCart();
        }
        catch(Exception e){
            System.out.println("Exception occurred: " + e.getMessage());
        }
       

    }

}
