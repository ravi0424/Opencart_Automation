package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccount {
    WebDriver driver;
    public MyAccount(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a")
    WebElement MyAccountLink;
    @FindBy(xpath="//div[@id='content']/h2[1]")
    WebElement MyAccount;
    @FindBy(linkText="Logout")
    WebElement LogoutLink;
    @FindBy(xpath="//*[@id=\"content\"]/div/div")
    WebElement continueButton;
    public String getMyAccountText() {
        try{
            return MyAccount.getText();
        } catch (Exception e) {
            return "";
        }
    }
    public void clickOnMyAccount() {
        MyAccountLink.click();
    }
    public void clickOnLogout() {
        LogoutLink.click();
    }
    public void clickOnContinue() {
        continueButton.click();
    }
}
