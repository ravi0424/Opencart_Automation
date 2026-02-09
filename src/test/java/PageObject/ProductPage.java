package PageObject;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class ProductPage {
    WebDriver driver;
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }
    By productImage = By.xpath("//div[@class='image']//img");
    By productName = By.linkText("iMac");
    By addToCartButton = By.xpath("//div[starts-with(@class, 'product-layout')]//button[1]");
    By successMessage = By.xpath("//div[starts-with(@class, 'alert alert-success')]");
    By viewcart = By.xpath("//div[contains(@class,'alert alert-success')]//a[2]");
    By shoppingCartLink = By.xpath("//*[@id='top-links']/ul/li[4]/a");
    By clickOnProduct = By.xpath("//*[@id=\"content\"]/div[3]/div/div/div[1]/a");
    public void clickOnProduct() {
        driver.findElement(clickOnProduct).click();
    }
    public String getProductName() {
        return driver.findElement(productName).getText();
    }
    public void clickOnAddToCart() {
        driver.findElement(addToCartButton).click();
    }
    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
    public  void clickOnViewCart() throws InterruptedException {
        Actions actions = new Actions(driver);
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .ignoring(ElementNotInteractableException.class);
        WebElement viewCartElement = wait.until(ExpectedConditions.elementToBeClickable(viewcart));
        actions.moveToElement(viewCartElement).keyDown(Keys.CONTROL).click().keyUp(Keys.CONTROL).perform();
    }
    public void clickOnShoppingCart() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(shoppingCartLink)).keyDown(Keys.CONTROL).click().keyUp(Keys.CONTROL).perform();
    }
}

