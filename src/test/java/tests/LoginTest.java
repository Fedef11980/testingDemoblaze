package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import io.qameta.allure.*;

import java.time.Duration;

public class LoginTest extends BaseTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    @Step("Inicializar el navegador y WebDriverWait")
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterMethod
    @Step("Cerrar el navegador")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "Verifica que un usuario pueda iniciar sesión correctamente")
    @Severity(SeverityLevel.CRITICAL)
    @Epic("Autenticación")
    @Feature("Inicio de sesión")
    public void testLogin() {
        openHomePageStep();

        LoginPage loginPage = new LoginPage(driver, wait);

        openLoginModalStep(loginPage);
        enterCredentialsStep(loginPage, "fede@mail.com", "Fede ");
        submitLoginStep(loginPage);
        handleAlertIfPresent();
        String loggedUser = getLoggedUserEmailStep(loginPage);
        System.out.println("Login correcto: " + loggedUser);
        Assert.assertNotNull(loggedUser, "El nombre de usuario no debería ser null después del login.");
        Assert.assertTrue(loggedUser.toLowerCase().contains("fede"),
                "El texto visible del usuario no contiene lo esperado.");
    }

    @Step("Abrir la página principal")
    private void openHomePageStep() {
        driver.get("https://www.demoblaze.com/index.html");
    }

    @Step("Abrir modal de login")
    private void openLoginModalStep(LoginPage loginPage) {
        loginPage.openLoginModal();
    }

    @Step("Ingresar credenciales con email: {0} y contraseña: {1}")
    private void enterCredentialsStep(LoginPage loginPage, String email, String password) {
        loginPage.enterCredentials(email, password);
    }

    @Step("Enviar formulario de login")
    private void submitLoginStep(LoginPage loginPage) {
        loginPage.submitLogin();
    }

    @Step("Obtener email del usuario logueado")
    private String getLoggedUserEmailStep(LoginPage loginPage) {
        return loginPage.getLoggedUsername(); // este método debería devolver el texto del navbar luego de login
    }

    @Step("Manejar alerta si está presente")
    private void handleAlertIfPresent() {
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alerta detectada: " + alert.getText());
            alert.accept();
        } catch (TimeoutException e) {
            // No hay alerta presente, seguir normalmente
        }
    }
}
