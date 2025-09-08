package pom.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pom.pages.*;

public class PurchaseTest {
    private static final Logger log = LoggerFactory.getLogger(PurchaseTest.class);
    private WebDriver driver;
    private static final String URL = "https://www.saucedemo.com/";
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(URL);
        loginPage = new LoginPage(driver);
    }

    @Parameters({"username", "password", "firstName", "lastName", "zipCode"})
    @Test(priority = 1)
    public void purchaseRandomProduct(String username, String password, String firstName, String lastName, String zipCode) {
        try {
            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            InventoryPage inventoryPage = loginPage.clickLogin();

            inventoryPage.addRandomProduct();
            CartPage cartPage = inventoryPage.openCart();

            CheckoutInfoPage checkoutInfoPage = cartPage.proceedCheckout();

            checkoutInfoPage.enterFirstname(firstName);
            checkoutInfoPage.enterLastname(lastName);
            checkoutInfoPage.enterPostalCode(zipCode);
            CheckoutOverviewPage checkoutOverviewPage = checkoutInfoPage.goToOverview();

            CheckoutCompletePage checkoutCompletePage = checkoutOverviewPage.finish();


            Assert.assertTrue(checkoutCompletePage.isThankYouVisible(), "Purchase not completed");
            log.info("Purchase comp´leted c:");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
