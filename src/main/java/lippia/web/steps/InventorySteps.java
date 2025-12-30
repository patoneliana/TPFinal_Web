package lippia.web.steps;
import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.InventoryService;
//import lippia.web.services.LoginService;

public class InventorySteps extends PageSteps {

    @Then("^se verifica que el usuario este en el main page")
    public void homepage() {
        InventoryService.verifica("homepage");
    }

    @When("^el usuario agrega el producto \"Sauce Labs Backpack\" al carrito$")
    public void agregar_product() { InventoryService.manejarProducto(true); }

    @When("^el usuario hace click en el botón \"Remove\"$")
    public void eliminar_product() { InventoryService.manejarProducto(false); }

    @Then("^se verifica el carrito")
    public void producto_agregado() {InventoryService.verifica("producto") ; }


}