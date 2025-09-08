package pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;
import java.util.Random;

public class InventoryPage extends BasePage {
    @FindBy(css = ".shopping_cart_link")
    private WebElement cartLink;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuBtn;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public void addRandomProduct() {
        List<WebElement> items = driver.findElements(By.cssSelector(".inventory_item"));
        WebElement chosen = items.get(new Random().nextInt(items.size()));
        WebElement addBtn = chosen.findElement(By.cssSelector("button.btn_inventory"));
        click(addBtn);
    }

    public void addThreeProducts() {
        List<WebElement> items = driver.findElements(By.cssSelector(".inventory_item"));
        for (int i = 0; i < Math.min(3, items.size()); i++) {
            WebElement addBtn = items.get(i).findElement(By.cssSelector("button.btn_inventory"));
            click(addBtn);
        }
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public void logout() {
        click(menuBtn);
        try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        click(logoutLink);
    }
}
