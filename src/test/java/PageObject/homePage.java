package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
public class homePage {
    WebDriver driver;
    public homePage(WebDriver driver) {
        this.driver = driver;
    }
    By Account = By.xpath("//a[@title=\"My Account\"]");
    By register = By.linkText("Register");
    By Login = By.linkText("Login");
    By search = By.xpath("//input[@name='search']");
    By searchButton = By.xpath("//span/button");
    public void clickOnSearchButton() {
        driver.findElement(searchButton).click();
    }
    public void SearchAProduct(String pname){
        driver.findElement(search).sendKeys(pname);
    }
    public void clickOnMyAccount() {
        driver.findElement(Account).click();
    }
    public void clickOnRegister() {
        driver.findElement(register).click();
    }
    public void clickOnLogin() {
        driver.findElement(Login).click();
    }
}
