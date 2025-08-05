package dataprovider;

import org.testng.annotations.DataProvider;

public class ProductData {

    @DataProvider(name = "productData")
    public static Object[][] getProductData() {
        return new Object[][] {
                { "Samsung galaxy s6", "Federico", "Uruguay", "Montevideo", "1234567812345678", "08", "2025" },
                { "Sony vaio i5", "Laura", "Uruguay", "Canelones", "8765432187654321", "09", "2026" }
        };
    }
}
