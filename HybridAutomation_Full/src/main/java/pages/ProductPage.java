package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import java.util.stream.Collectors;

public class ProductPage {
    private WebDriver driver;
    private By inventory = By.className("inventory_item_name");
    private By addBtn = By.cssSelector("button[data-test^='add-to-cart']");
    public ProductPage(WebDriver driver) { this.driver = driver; }
    public List<String> getProductNames() {
        return driver.findElements(inventory).stream().map(e->e.getText()).collect(Collectors.toList());
    }
    public void addFirstProductToCart() { driver.findElements(addBtn).get(0).click(); }
}
