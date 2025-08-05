package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Verifica que el producto esté en el carrito
    public boolean isProductInCart(String productName) {
        By productLocator = By.xpath("//td[text()='" + productName + "']");
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(productLocator)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
