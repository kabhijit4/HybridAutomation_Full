package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    private By user = By.id("user-name");
    private By pass = By.id("password");
    private By loginBtn = By.id("login-button");
    private By error = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) { this.driver = driver; }
    public void goToLogin(String baseUrl) { driver.get(baseUrl); }
    public void enterUser(String u) { driver.findElement(user).clear(); driver.findElement(user).sendKeys(u); }
    public void enterPass(String p) { driver.findElement(pass).clear(); driver.findElement(pass).sendKeys(p); }
    public void clickLogin() { driver.findElement(loginBtn).click(); }
    public boolean isErrorDisplayed() { return driver.findElements(error).size()>0; }
}
