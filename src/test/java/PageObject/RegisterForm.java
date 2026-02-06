package PageObject;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
public class RegisterForm {
    WebDriver driver;
    public RegisterForm(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath="//input[@name='firstname']") WebElement firstNameField;
    @FindBy(xpath="//input[@name='lastname']") WebElement lastNameField;
    @FindBy(xpath="//input[@name='email']") WebElement emailField;
    @FindBy(xpath="//input[@name='telephone']") WebElement telephoneField;
    @FindBy(xpath="//input[@name='password']") WebElement passwordField;
    @FindBy(xpath="//input[@name='confirm']") WebElement confirmPasswordField;
    @FindBy(xpath="//input[@name='agree']") WebElement privacyPolicyCheckbox;
    @FindBy(xpath="//input[@value='Continue']") WebElement continueButton;
    @FindBy(xpath="//div[@id=\"content\"]//p") public WebElement AccountCreatedMessage;

    public void setFirstName(String firstName) {
        firstNameField.sendKeys(firstName);
    }
    public void setLastName(String lastName) {
        lastNameField.sendKeys(lastName);
    }
    public void setEmail(String email) {
        emailField.sendKeys(email);
    }
    public void setTelephone(String telephone) {
        telephoneField.sendKeys(telephone);
    }
    public void setPassword(String password) {
        passwordField.sendKeys(password);
    }
    public void setConfirmPassword(String confirmPassword) {
        confirmPasswordField.sendKeys(confirmPassword);
    }
    public void checkPrivacyPolicy() {
        privacyPolicyCheckbox.click();
    }
    public void clickContinue() {
        continueButton.click();
    }
    public String isAccountCreated() {
        return AccountCreatedMessage.getText();
    }   



}
