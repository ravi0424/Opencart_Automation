package PageObject;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
public class ImacPage {
    WebDriver driver;
    public ImacPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath="//div[@class='btn-group']/button[2]") WebElement compareButton;
    @FindBy(xpath="//div[starts-with(@class, 'alert alert-success')]") WebElement msg;
    @FindBy(linkText="product comparison") WebElement productComparision;
    @FindBy(xpath="//button[@id=\"button-cart\"]") WebElement addToCart;
    @FindBy(linkText="shopping cart") WebElement shoppingcart;
    public void clickOnCompareButton() {
        compareButton.click();
    }
    public String getSucessMsg(){
        return msg.getText();
    }
    public void clickProduct(){
        productComparision.click();
    }
    public void clickaddToCart(){
        addToCart.click();
    }

    public void clickonShoppingCart(){
        shoppingcart.click();
    }
}
