package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By addToCartButton = By.cssSelector(".btn.btn-default.cart");

    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();
    }

    public void goToCart() {
        WebElement viewCart = driver.findElement(By.cssSelector("a[href='/view_cart']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCart);
    }

}
