package pom.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pom.pages.InventoryPage;
import pom.pages.LoginPage;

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
    }

    @Parameters({"username", "password"})
    @Test(priority = 1)
    public void purchaseRandomProduct(String username, String password) {
        try {
            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
