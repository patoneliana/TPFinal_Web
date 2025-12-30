package lippia.web.steps;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;

import lippia.web.constants.LoginConstants;
import lippia.web.services.CheckoutService;
import lippia.web.services.InventoryService;
import lippia.web.services.LoginService;

public class CheckoutSteps extends PageSteps {

    @Then("se verifica que el usuario este en el home page")
    public void visualizaSideBarMenu() {  CheckoutService.visualizarSideBarMenu(); }


    @When("el usuario inicia el checkout")
    public void iniciarElCheckout() {
        CheckoutService.iniciarCheckout();
    }

    @And("el usuario completa los datos personales nombre (.*) apellido (.*) codigo (.*)$")
    public void completarLosDatosPersonales(String name, String lastname, String codepostal) {
        CheckoutService.completarDatos(name, lastname, codepostal);
    }

//    @When("^el usuario hace click en el botón Continue")
//    public void continue_click() { CheckoutService.clickContinueButton(); }

    @Then("el usuario visualiza el resumen de la compra")
    public void visualizaElResumenDeLaCompra() {
        CheckoutService.visualizarDetalleCompra();
    }

    @And("el resumen de compra es el correcto")
    public void validarResumenCompra() {
        CheckoutService.validarResumenCompra();
    }

    @And("el usuario visualiza el mensaje de compra exitosa")
    public void visualizarMensajeDeCompraExitosa() {
        CheckoutService.finalizarCompra();
    }

    @Then("^el usuario visualiza el mensaje de error \"(.*)\"$")
    public void mensajeDeError(String mensajeEsperado) {
        CheckoutService.visualizarMensajeError(mensajeEsperado);
    }


}
