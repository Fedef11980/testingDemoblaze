package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    private WebDriver driver;
    private By productLink = By.xpath("//a[text()='Samsung galaxy s6']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Seleccionar el producto Samsung Galaxy S6")
    public ProductPage clickOnProduct() {
        WebElement product = driver.findElement(productLink);
        product.click();
        return new ProductPage(driver);
    }
}

