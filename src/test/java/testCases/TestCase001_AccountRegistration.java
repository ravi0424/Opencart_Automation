package testCases;

import PageObject.*;
import testBase.BasicSetup;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import org.testng.Assert;
public class TestCase001_AccountRegistration extends BasicSetup {
    @Parameters({"firstname", "lastname", "email", "telephone", "password"})
    @Test(priority=1)
    public void testAccountRegistration(String firstName, String lastName, String email, String telephone, String password) {
        logger.info("Starting Test Case: Account Registration");
        try{
            homePage hp = new homePage(driver);
            hp.clickOnMyAccount();
            logger.info("Clicked on My Account");
            hp.clickOnRegister();
            logger.info("Clicked on Register");
            RegisterForm rf = new RegisterForm(driver);
            logger.info("Filling out registration form");
            rf.setFirstName(firstName);
            rf.setLastName(lastName);
            rf.setEmail(email);
            rf.setTelephone(telephone);
            rf.setPassword(password);
            rf.setConfirmPassword(password);
            rf.checkPrivacyPolicy();
            rf.clickContinue();
            String message = rf.isAccountCreated();
            logger.info("Account creation message: " + message);
            Assert.assertTrue(message.contains("Congratulations! Your new account has been successfully created!"));
        } catch (Throwable e) {
            logger.error("Error occurred during account registration: " + e.getMessage());
            logger.debug(e);
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
        //Assert.assertEquals(message, "Congratulations! Your new account has been successfully created!");
    }
    
}
