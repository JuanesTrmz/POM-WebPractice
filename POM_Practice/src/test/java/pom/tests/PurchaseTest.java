package pom.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", new java.util.HashMap<String, Object>() {{
            put("credentials_enable_service", false);
            put("profile.password_manager_enabled", false);
        }});
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-extensions");
        options.addArguments("--incognito"); // evita sesiones guardadas con passwords
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");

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
            closePasswordPopupIfPresent();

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

    @Parameters({"username", "password"})
    @Test(priority = 2)
    public void removeThreeItemsFromCart(String username, String password) {
        try {
            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            InventoryPage inventoryPage = loginPage.clickLogin();
            closePasswordPopupIfPresent();

            inventoryPage.addThreeProducts();

            CartPage cartPage = inventoryPage.openCart();

            Assert.assertEquals(cartPage.itemsCount(), 3, "Cart should have 3 items before removal");
            cartPage.removeAllItems();
            Assert.assertEquals(cartPage.itemsCount(), 0, "Cart should be empty after removal");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Parameters({"username", "password"})
    @Test(priority = 3)
    public void logOutFromPage(String username, String password) {
        try {
            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            InventoryPage inventoryPage = loginPage.clickLogin();
            closePasswordPopupIfPresent();

            inventoryPage.logout();
            LoginPage backToLoginPage = new LoginPage(driver);

            Assert.assertTrue(backToLoginPage.isLoginBtnVisible(), "Logout failed: user is not back on login page");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    public void closePasswordPopupIfPresent() {
        try {
            WebElement okButton = driver.findElement(By.xpath("//button[text()='OK']"));
            if (okButton.isDisplayed()) {
                okButton.click();
            }
        } catch (Exception ignored) {
        }
    }
}
