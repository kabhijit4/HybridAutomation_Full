package managers;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;

public class PageObjectManager {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    public PageObjectManager(WebDriver driver) { this.driver = driver; }
    public LoginPage getLoginPage() { return (loginPage==null)? loginPage=new LoginPage(driver): loginPage; }
    public ProductPage getProductPage() { return (productPage==null)? productPage=new ProductPage(driver): productPage; }
    public CartPage getCartPage() { return (cartPage==null)? cartPage=new CartPage(driver): cartPage; }
}
