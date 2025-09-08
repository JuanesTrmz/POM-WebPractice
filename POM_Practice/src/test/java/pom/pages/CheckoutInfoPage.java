package pom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutInfoPage extends BasePage {
    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;

    @FindBy(id = "continue")
    private WebElement continueBtn;

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstname(String firstName) {
        firstNameInput.sendKeys(firstName);
    }

    public void enterLastname(String lastname) {
        lastNameInput.sendKeys(lastname);
    }

    public void enterPostalCode(String postalCode) {
        postalCodeInput.sendKeys(postalCode);
    }

    public CheckoutOverviewPage goToOverview() {
        click(continueBtn);
        return new CheckoutOverviewPage(driver);
    }
}
