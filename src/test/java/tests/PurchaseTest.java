package tests;

import dataprovider.ProductData;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.PurchasePage;

public class PurchaseTest extends BaseTest {

    private PurchasePage purchasePage;

    @BeforeMethod
    public void setUpPage() {
        purchasePage = new PurchasePage(driver, wait);
    }

    @Test(dataProvider = "productData", dataProviderClass = ProductData.class)
    public void testPurchaseFlow(String product, String name, String country, String city, String card, String month, String year) {
        try {
            purchasePage.goToHomePage();

            if (product.toLowerCase().contains("samsung")) {
                purchasePage.addProductToCart("Phones", product);
            } else {
                purchasePage.addProductToCart("Laptops", product);
            }

            purchasePage.goToCartAndPlaceOrder();
            purchasePage.fillPurchaseForm(name, country, city, card, month, year);
            purchasePage.confirmPurchase();

            String confirmationText = purchasePage.handleConfirmation();

            if (confirmationText.contains("Id")) {
                System.out.println("✔ Compra exitosa para " + name + " - Producto: " + product);
            } else {
                System.out.println("✘ La compra falló para " + name + " - Producto: " + product);
            }

        } catch (Exception e) {
            System.out.println("✘ Excepción durante la compra para " + name + " - Producto: " + product);
            e.printStackTrace();
        }
    }
}




