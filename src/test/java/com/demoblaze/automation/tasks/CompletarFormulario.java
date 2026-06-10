package com.demoblaze.automation.tasks;

import com.demoblaze.automation.userinterfaces.ContenedorDeElementos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class CompletarFormulario implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ContenedorDeElementos.MENU_CARRITO),
                Click.on(ContenedorDeElementos.BOTON_ABRIR_FORMULARIO),
                Enter.theValue("Ricardo Gonzalo").into(ContenedorDeElementos.CAMPO_NOMBRE),
                Enter.theValue("1234567890123456").into(ContenedorDeElementos.CAMPO_TARJETA),
                Click.on(ContenedorDeElementos.BOTON_FINALIZAR_PAGO)
        );
    }

    public static CompletarFormulario dePago() {
        return Tasks.instrumented(CompletarFormulario.class);
    }
}