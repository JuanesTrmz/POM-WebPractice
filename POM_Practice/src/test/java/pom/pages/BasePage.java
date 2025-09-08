package pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    public WebDriver driver;
    private WebDriverWait wait;
    private static final int TIMEOUT = 10;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement w) {
        wait.until(ExpectedConditions.elementToBeClickable(w)).click();
    }

    protected void type(WebElement w, String text) {
        wait.until(ExpectedConditions.visibilityOf(w));
        w.clear();
        w.sendKeys(text);
    }

    protected String textOf(WebElement w) {
        return wait.until(ExpectedConditions.visibilityOf(w)).getText();
    }

}
