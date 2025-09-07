package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import pages.ProductPage;

public class ProductsTest {

    WebDriver driver;
    LoginPage loginPage;
    ProductPage productPage;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com");

        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);

        loginPage.closeCookiePopup();
        loginPage.goToLoginPage();
        loginPage.enterEmail("kucuktugce1994@gmail.com");
        loginPage.enterPassword("hfq8@gygp5TJi@M");
        loginPage.clickLoginButton();
    }

    @Test
    public void addFirstProductToCart() {
        WebElement firstProduct = driver.findElement(By.xpath("(//a[contains(text(),'View Product')])[1]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProduct);

        productPage.clickAddToCart();
        productPage.goToCart();

        System.out.println("Navigated to the cart page: " + driver.getCurrentUrl());
    }


    @After
    public void tearDown() {
        driver.quit();
    }
}
