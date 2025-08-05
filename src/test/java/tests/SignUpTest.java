package tests;

import org.testng.annotations.Test;
import io.qameta.allure.*;
import org.testng.Assert;
import pages.SignUpPage;

@Epic("DemoBlaze")
@Feature("Registro de Usuario")
public class SignUpTest extends BaseTest {

    @Test(description = "Verifica el registro de usuario nuevo")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test que completa el formulario de registro y valida la alerta resultante")
    public void testSignUp() {
        SignUpPage signUpPage = new SignUpPage(driver, wait);

        openHomePageStep(signUpPage);
        openSignUpModalStep(signUpPage);
        fillSignUpFormStep(signUpPage, "fede@mail.com", "Fede ");
        submitSignUpStep(signUpPage);

        String alertText = handleAlertStep(signUpPage);
        System.out.println("Alerta recibida: " + alertText);

        Assert.assertNotNull(alertText, "El mensaje de la alerta no debe ser null");
        Assert.assertFalse(alertText.trim().isEmpty(), "El mensaje de la alerta no debe estar vacío");
    }

    @Step("Abrir la página principal")
    private void openHomePageStep(SignUpPage page) {
        page.openHomePage();
    }

    @Step("Abrir modal de registro")
    private void openSignUpModalStep(SignUpPage page) {
        page.openSignUpModal();
    }

    @Step("Completar formulario de registro con usuario: {1}")
    private void fillSignUpFormStep(SignUpPage page, String username, String password) {
        page.fillSignUpForm(username, password);
    }

    @Step("Enviar formulario de registro")
    private void submitSignUpStep(SignUpPage page) {
        page.submitSignUp();
    }

    @Step("Capturar y aceptar alerta")
    private String handleAlertStep(SignUpPage page) {
        return page.handleAlert();
    }
}
