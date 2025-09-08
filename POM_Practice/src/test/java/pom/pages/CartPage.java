package pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(id = "checkout")
    private WebElement checkoutBtn;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutInfoPage proceedCheckout() {
        click(checkoutBtn);
        return new CheckoutInfoPage(driver);
    }

    public int itemsCount() {
        return driver.findElements(By.cssSelector(".cart_item")).size();
    }

    public void removeAllItems() {
        List<WebElement> removeButtons = driver.findElements(By.xpath("//button[text()='Remove']"));
        for (WebElement b : removeButtons) {
            click(b);
        }
    }
}
