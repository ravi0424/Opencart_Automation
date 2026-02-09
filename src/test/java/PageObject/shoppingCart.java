package PageObject;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
public class shoppingCart {
    WebDriver driver;
    public shoppingCart(WebDriver driver){
        this.driver= driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath="//*[@id='content']/form/div/table/tbody/tr/td[1]/a/img") WebElement prodImage;
    public boolean isProductImageDisplayed(){
        return prodImage.isDisplayed();
     }

}
