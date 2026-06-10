package com.demoblaze.automation.tasks;

import com.demoblaze.automation.userinterfaces.ContenedorDeElementos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.core.Serenity;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AgregarProductos implements Task {

    private final String primerProducto;
    private final String segundoProducto;

    public AgregarProductos(String producto1, String producto2) {
        this.primerProducto = producto1;
        this.segundoProducto = producto2;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // 1. Abrir la página web de la tienda
        actor.attemptsTo(Open.url(ContenedorDeElementos.URL_TIENDA));

        // 2. Buscar y añadir el primer producto
        actor.attemptsTo(
                Click.on(ContenedorDeElementos.SELECCIONAR_PRODUCTO.of(primerProducto)),
                Click.on(ContenedorDeElementos.BOTON_ANADIR_CARRITO)
        );
        manejarAlertaEmergente();

        // 3. Regresar al inicio y añadir el segundo producto
        actor.attemptsTo(
                Open.url(ContenedorDeElementos.URL_TIENDA),
                Click.on(ContenedorDeElementos.SELECCIONAR_PRODUCTO.of(segundoProducto)),
                Click.on(ContenedorDeElementos.BOTON_ANADIR_CARRITO)
        );
        manejarAlertaEmergente();
    }

    // Método de soporte para aceptar automáticamente el aviso flotante de la web ("Product added")
    private void manejarAlertaEmergente() {
        try {
            WebDriverWait espera = new WebDriverWait(Serenity.getDriver(), Duration.ofSeconds(5));
            espera.until(ExpectedConditions.alertIsPresent());
            Serenity.getDriver().switchTo().alert().accept();
        } catch (Exception e) {
            // Si no aparece o ya se cerró, continúa con la prueba
        }
    }

    public static AgregarProductos alCarrito(String producto1, String producto2) {
        return Tasks.instrumented(AgregarProductos.class, producto1, producto2);
    }
}