package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;
    private By checkout = By.id("checkout");
    public CartPage(WebDriver driver) { this.driver = driver; }
    public void goToCart() { driver.get("https://www.saucedemo.com/cart.html"); }
    public void clickCheckout() { driver.findElement(checkout).click(); }
}
