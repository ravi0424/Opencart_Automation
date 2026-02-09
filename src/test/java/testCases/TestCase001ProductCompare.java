package testCases;

import org.apache.commons.math3.stat.descriptive.summary.Product;
import org.testng.annotations.Test;

import PageObject.ImacPage;
import PageObject.ProductPage;
import PageObject.homePage;
import testBase.BasicSetup;
import org.testng.Assert;
public class TestCase001ProductCompare extends BasicSetup {
    @Test
    public void compareProducts(){
        homePage hp = new homePage(driver);
        hp.SearchAProduct("iMac");
        hp.clickOnSearchButton();
        ProductPage pp = new ProductPage(driver);
        pp.clickOnProduct();
        ImacPage ip = new ImacPage(driver);
        ip.clickOnCompareButton();
        
        Assert.assertTrue(ip.getSucessMsg().contains("Success: You have added "));
        ip.clickProduct();

    }

}
