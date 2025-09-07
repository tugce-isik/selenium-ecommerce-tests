package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By cookieCloseButton = By.cssSelector(".fc-button.fc-cta-consent.fc-primary-button");
    By signupLoginLink = By.linkText("Signup / Login");
    By emailInput = By.cssSelector("input[data-qa='login-email']");
    By passwordInput = By.cssSelector("input[data-qa='login-password']");
    By loginButton = By.cssSelector("button[data-qa='login-button']");

    public void closeCookiePopup() {
        try {
            if(driver.findElement(cookieCloseButton).isDisplayed()) {
                driver.findElement(cookieCloseButton).click();
            }
        } catch (Exception e) {
            // popup yoksa hata verme
        }
    }

    public void goToLoginPage() {
        driver.findElement(signupLoginLink).click();
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public boolean isLoginSuccessful() {
        try {
            return driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
