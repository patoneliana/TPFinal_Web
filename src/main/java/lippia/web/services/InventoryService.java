package lippia.web.services;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.CheckoutConstants;
import lippia.web.constants.InventoryConstants;
import org.testng.Assert;

public class InventoryService extends ActionManager {

    public static void manejarProducto(boolean agregar)
    {
        waitPresence(agregar?InventoryConstants.ADD_BACKPACK_XPATH:InventoryConstants.BUTTON_REMOVE_XPATH);
        click(agregar?InventoryConstants.BUTTON_ADD_CART_XPATH:InventoryConstants.BUTTON_REMOVE_XPATH);
        System.out.println(agregar ? "Producto agregado al carrito" : "Producto eliminado del carrito");
    }
    public static void verifica(String opcion)
    {
        switch (opcion) {
            case "producto":
                boolean carroVacio = !isPresent(InventoryConstants.CART_COUNTER_XPATH);
                System.out.println(carroVacio ? "Carrito vacío" : "Cantidad: " + waitVisibility(InventoryConstants.CART_COUNTER_XPATH).getText());
                break;
            case "homepage":
                waitVisibility(CheckoutConstants.BUTTON_SIDE_MENU_XPATH);
                Assert.assertTrue(isPresent(CheckoutConstants.BUTTON_SIDE_MENU_XPATH));
                break;
            default:
        }
    }
}