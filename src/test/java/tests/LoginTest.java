package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;

import static org.junit.Assert.assertTrue;

public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com");

        loginPage = new LoginPage(driver);
    }

    @Test
    public void loginTest() {
        loginPage.closeCookiePopup();
        loginPage.goToLoginPage();
        loginPage.enterEmail("kucuktugce1994@gmail.com");
        loginPage.enterPassword("hfq8@gygp5TJi@M");
        loginPage.clickLoginButton();

        assertTrue("Your email or password is incorrect!", loginPage.isLoginSuccessful());
        System.out.println("Login successful!");
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
