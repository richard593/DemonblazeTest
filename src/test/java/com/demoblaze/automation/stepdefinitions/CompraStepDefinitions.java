package com.demoblaze.automation.stepdefinitions;

import com.demoblaze.automation.tasks.AgregarProductos;
import com.demoblaze.automation.tasks.CompletarFormulario;
import com.demoblaze.automation.userinterfaces.ContenedorDeElementos;
import io.cucumber.java.Before;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import net.serenitybdd.screenplay.questions.Text;

public class CompraStepDefinitions {

    @Before
    public void configurarEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario se encuentra en la pagina de inicio")
    public void queElUsuarioSeEncuentraEnLaPaginaDeInicio() {
        OnStage.theActorCalled("Ricardo");
    }

    @Cuando("agrega los productos {string} y {string} al carrito")
    public void agregaLosProductosYAlCarrito(String prod1, String prod2) {
        OnStage.theActorInTheSpotlight().attemptsTo(AgregarProductos.alCarrito(prod1, prod2));
    }

    @Cuando("visualiza el carrito para proceder al pago")
    public void visualizaElCarritoParaProcederAlPago() {
        OnStage.theActorInTheSpotlight().attemptsTo(CompletarFormulario.dePago());
    }

    @Entonces("el sistema confirma la compra mostrando el mensaje {string}")
    public void elSistemaConfirmaLaCompraMostrandoElMensaje(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(Text.of(ContenedorDeElementos.MENSAJE_EXITOSO), containsString(mensajeEsperado))
        );
    }
}