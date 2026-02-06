package testCases;
import org.testng.annotations.Test;

import org.testng.Assert;
import testBase.BasicSetup;
import PageObject.*;
import Utilities.DP;
public class TestCase001LoginToAcc extends BasicSetup {
    @Test(dataProvider="LoginCredentials",dataProviderClass=DP.class)
    void loginToAccounts(String email, String password, String ExpStatus) {
        logger.info("Starting Test Case: Login to Account");
        try{
            homePage hp = new homePage(driver);
            hp.clickOnMyAccount();  
            logger.info("Clicked on My Account");
            hp.clickOnLogin();
            Login loginPage = new Login(driver);
            logger.info("Filling out login form");
            if(email.equals("$")) loginPage.setEmail("");
            else loginPage.setEmail(email);
            loginPage.setPassword(password);
            loginPage.clickLogin();
            if(ExpStatus.equalsIgnoreCase("Valid")) {
                MyAccount myAccPage = new MyAccount(driver);
                String myAccText = myAccPage.getMyAccountText();
                Assert.assertTrue(myAccText.contains("My Account") && driver.getCurrentUrl().contains("route=account/account"));
                logger.info("Login test passed for valid credentials. Cleaning up by logging out.");
                Assert.assertTrue(driver.getCurrentUrl().contains("route=account/account"));
                System.out.println("clicking on MyAccount");
                myAccPage.clickOnMyAccount();
                System.out.println("clicking on Logout");
                myAccPage.clickOnLogout();
                System.out.println("clicking on Continue");
                myAccPage.clickOnContinue();
                if(driver.getCurrentUrl().contains("route=common/home")) logger.info("Logged out successfully.");
                else logger.error("Logout failed.");
            } else if(ExpStatus.equalsIgnoreCase("Invalid")) {
                String alertMessage = loginPage.getAlertMessage();
                Assert.assertTrue(alertMessage.contains("Warning: No match for E-Mail Address and/or Password.")&& driver.getCurrentUrl().contains("route=account/login"));
                logger.info("Invalid login attempt detected as expected: "+driver.getCurrentUrl()+"$ "+alertMessage);
            }
        }catch(Exception e){
            logger.error("Error occurred during login: " + e.getMessage());
            logger.debug(e);
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
