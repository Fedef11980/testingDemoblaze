package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void test() {
        // 1. Ir al sitio
        driver.get("https://www.demoblaze.com/index.html");

        // 2. Esperar el logo
        By logo = By.id("nava");
        wait.until(ExpectedConditions.visibilityOfElementLocated(logo));

        // 3. Hacer clic en "Samsung galaxy s6"
        By phoneTitle = By.xpath("//a[text()='Samsung galaxy s6']");
        WebElement phone = wait.until(ExpectedConditions.elementToBeClickable(phoneTitle));
        phone.click();

        // 4. Esperar y hacer click en "Add to cart"
        By addToCartBtn = By.linkText("Add to cart");
        WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        addToCart.click();

        // 5. Esperar la alerta y aceptarla
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        // 6. Ir al carrito
        By cartLink = By.id("cartur");
        driver.findElement(cartLink).click();

        // 7. Esperar que aparezca el producto en el carrito
        By productInCart = By.xpath("//td[text()='Samsung galaxy s6']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(productInCart));
        System.out.println("✔ El producto fue agregado correctamente al carrito.");
    }
}


