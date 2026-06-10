package com.demoblaze.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ContenedorDeElementos {

    // Dirección de la página
    public static final String URL_TIENDA = "https://www.demoblaze.com/";

    // Selector dinámico para dar clic a cualquier producto usando su nombre de texto
    public static final Target SELECCIONAR_PRODUCTO = Target.the("Producto para comprar")
            .locatedBy("//a[contains(text(),'{0}')]");

    // Botón verde "Add to cart"
    public static final Target BOTON_ANADIR_CARRITO = Target.the("Botón Add to cart")
            .locatedBy("//a[contains(text(),'Add to cart')]");

    // Enlace "Cart" en el menú superior
    public static final Target MENU_CARRITO = Target.the("Enlace de navegación al carrito")
            .located(By.id("cartur"));

    // Botón "Place Order" dentro del carrito
    public static final Target BOTON_ABRIR_FORMULARIO = Target.the("Botón Place Order")
            .locatedBy("//button[contains(text(),'Place Order')]");

    // Campos del formulario modal
    public static final Target CAMPO_NOMBRE = Target.the("Campo Nombre").located(By.id("name"));
    public static final Target CAMPO_TARJETA = Target.the("Campo Tarjeta de Crédito").located(By.id("card"));

    // Botón final "Purchase" para confirmar el pago
    public static final Target BOTON_FINALIZAR_PAGO = Target.the("Botón Purchase").locatedBy("//button[contains(text(),'Purchase')]");

    // Mensaje de éxito que aparece tras la compra
    public static final Target MENSAJE_EXITOSO = Target.the("Mensaje de éxito")
            .locatedBy("//h2[contains(text(),'Thank you for your purchase!')]");
}