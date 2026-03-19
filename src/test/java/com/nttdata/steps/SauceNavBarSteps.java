package com.nttdata.steps;

import com.nttdata.screens.SauceNavBarScreen;
import net.serenitybdd.annotations.Step;

public class SauceNavBarSteps {
    SauceNavBarScreen navBarScreen;

    @Step("Click en el menu")
    public void clickMenu() {
        navBarScreen.clickMenu();
    }

    @Step("Click en el carrito")
    public void clickCarrito() {
        navBarScreen.clickCarrito();
    }
}
