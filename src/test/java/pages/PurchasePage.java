package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PurchasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private static final By HOME_LOGO = By.id("nava");
    private static final By CART_LINK = By.id("cartur");
    private static final By CART_TABLE = By.id("tbodyid");
    private static final By PLACE_ORDER_BUTTON = By.xpath("//button[text()='Place Order']");
    private static final By ORDER_MODAL = By.id("orderModal");
    private static final By ADD_TO_CART_LINK = By.linkText("Add to cart");
    private static final By PURCHASE_BUTTON = By.xpath("//button[text()='Purchase']");
    private static final By OK_BUTTON = By.xpath("//button[text()='OK']");
    private static final By CONFIRMATION_ALERT = By.cssSelector(".sweet-alert.showSweetAlert.visible");

    private static final By NAME_FIELD = By.id("name");
    private static final By COUNTRY_FIELD = By.id("country");
    private static final By CITY_FIELD = By.id("city");
    private static final By CARD_FIELD = By.id("card");
    private static final By MONTH_FIELD = By.id("month");
    private static final By YEAR_FIELD = By.id("year");

    public PurchasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void goToHomePage() {
        driver.get("https://www.demoblaze.com/index.html");
        wait.until(ExpectedConditions.visibilityOfElementLocated(HOME_LOGO));
        waitShort();
    }

    public void selectCategory(String category) {
        By categoryLocator = By.xpath("//a[contains(@class,'list-group-item') and text()='" + category + "']");
        WebElement categoryElement = wait.until(ExpectedConditions.elementToBeClickable(categoryLocator));
        scrollTo(categoryElement);
        categoryElement.click();
        waitShort();
    }

    public void selectProduct(String productName) {
        By productLocator = By.xpath("//a[text()='" + productName + "']");
        WebElement productElement = wait.until(ExpectedConditions.elementToBeClickable(productLocator));
        scrollTo(productElement);
        productElement.click();
        waitShort();
    }

    public void addToCart() {
        WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(ADD_TO_CART_LINK));
        addToCartButton.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        waitShort();
    }

    public void goToCartAndPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(CART_LINK)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(CART_TABLE));
        wait.until(ExpectedConditions.elementToBeClickable(PLACE_ORDER_BUTTON)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(ORDER_MODAL));
    }

    public void fillPurchaseForm(String name, String country, String city, String card, String month, String year) {
        clearAndFill(NAME_FIELD, name);
        clearAndFill(COUNTRY_FIELD, country);
        clearAndFill(CITY_FIELD, city);
        clearAndFill(CARD_FIELD, card);
        clearAndFill(MONTH_FIELD, month);
        clearAndFill(YEAR_FIELD, year);
        waitShort();
    }

    public void confirmPurchase() {
        wait.until(ExpectedConditions.elementToBeClickable(PURCHASE_BUTTON)).click();
    }

    public String handleConfirmation() {
        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(CONFIRMATION_ALERT));
        String message = confirmation.getText();
        wait.until(ExpectedConditions.elementToBeClickable(OK_BUTTON)).click();
        return message;
    }

    public void addProductToCart(String category, String productName) {
        goToHomePage();
        selectCategory(category);
        selectProduct(productName);
        addToCart();
    }

    public boolean isProductInCart(String productName) {
        wait.until(ExpectedConditions.elementToBeClickable(CART_LINK)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(CART_TABLE));
        try {
            return driver.findElement(By.xpath("//td[contains(text(),'" + productName + "')]")).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public int getCartItemCount() {
        wait.until(ExpectedConditions.elementToBeClickable(CART_LINK)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(CART_TABLE));
        return driver.findElements(By.xpath("//tbody[@id='tbodyid']/tr")).size();
    }

    private void clearAndFill(By locator, String value) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(locator));
        field.clear();
        field.sendKeys(value);
    }

    private void scrollTo(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        waitShort();
    }

    private void waitShort() {
        try {
            Thread.sleep(1000); // configurable short wait for visual delay/loading
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
