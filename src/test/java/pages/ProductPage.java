package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {

    private WebDriver driver;
    private By addToCartBtn = By.linkText("Add to cart");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Agregar el producto al carrito")
    public void addToCart() {
        WebElement btn = driver.findElement(addToCartBtn);
        btn.click();
    }

    @Step("Aceptar alerta de confirmación")
    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }
}
