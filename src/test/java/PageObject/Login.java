package PageObject;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
public class Login {
    WebDriver driver;
    public Login(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath="//input[@name='email']")
    WebElement txtEmail;
    @FindBy(xpath="//input[@name='password']")
    WebElement txtPassword;
    @FindBy(xpath="//input[@value='Login']")
    WebElement btnLogin;

    @FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
    WebElement alertMessage;

    public void setEmail(String email) {
        txtEmail.sendKeys(email);
    }
    public void setPassword(String password) {
        txtPassword.sendKeys(password);
    }
    public void clickLogin() {
        btnLogin.click();
    }

    public String getAlertMessage() {
        try {
            return alertMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
