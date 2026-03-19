package com.nttdata.steps;

import com.nttdata.screens.SauceCartScreen;
import net.serenitybdd.annotations.Step;
import org.junit.Assert;

public class SauceCartSteps {
    SauceCartScreen cartScreen;

    @Step("Validar que el carrito se actualizo")
    public void validarCarritoActualizado() {
        Assert.assertTrue(
                "El carrito esta vacio",
                cartScreen.validarCarritoActualizado());
    }
}
