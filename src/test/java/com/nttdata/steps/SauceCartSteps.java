package com.nttdata.steps;

import com.nttdata.screens.SauceCartScreen;
import org.junit.Assert;

public class SauceCartSteps {
    SauceCartScreen cartScreen;

    public void validarCarritoActualizado() {
        Assert.assertTrue("El carrito esta vacio", cartScreen.validarCarritoActualizado());
    }
}
