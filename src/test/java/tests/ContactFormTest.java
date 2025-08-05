package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactPage;

@Epic("Formulario de Contacto")
@Feature("Envío de mensajes desde el formulario de contacto")
public class ContactFormTest extends BaseTest {

    @Test(description = "Verifica el envío correcto del formulario de contacto")
    @Severity(SeverityLevel.CRITICAL)
    public void testContactForm() {
        openHomePageStep();
        ContactPage contactPage = new ContactPage(driver, wait);
        openContactFormStep(contactPage);
        fillContactFormStep(contactPage, "fede@mail.com", "Fede Gallo", "haciendo una prueba");
        submitFormStep(contactPage);
        String alertText = getAlertTextStep(contactPage);
        System.out.println("Alerta recibida: " + alertText);
        Assert.assertNotNull(alertText, "La alerta no debe ser nula.");
        Assert.assertFalse(alertText.trim().isEmpty(), "La alerta no debe estar vacía.");
    }

    @Step("Abrir la página principal")
    private void openHomePageStep() {
        driver.get("https://www.demoblaze.com/index.html");
    }

    @Step("Abrir formulario de contacto")
    private void openContactFormStep(ContactPage contactPage) {
        contactPage.openContactForm();
    }

    @Step("Completar formulario de contacto con email: {1}, nombre: {2} y mensaje: {3}")
    private void fillContactFormStep(ContactPage contactPage, String email, String name, String message) {
        contactPage.fillContactForm(email, name, message);
    }

    @Step("Enviar formulario de contacto")
    private void submitFormStep(ContactPage contactPage) {
        contactPage.submitForm();
    }

    @Step("Obtener texto de la alerta y aceptar")
    private String getAlertTextStep(ContactPage contactPage) {
        return contactPage.getAlertTextAndAccept();
    }
}
