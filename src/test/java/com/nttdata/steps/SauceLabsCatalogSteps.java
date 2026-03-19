package com.nttdata.steps;

import com.nttdata.screens.SauceCatalogScreen;
import com.nttdata.screens.SauceNavBarScreen;
import net.serenitybdd.annotations.Step;
import org.junit.Assert;

public class SauceLabsCatalogSteps {
    SauceCatalogScreen catalogScreen;
    SauceNavBarScreen navBarScreen;

    @Step("Validar que estamos en la ventana inicial de la app")
    public void validarVentanaInicial() {
        Assert.assertTrue("No se encuentra en la ventana inicial de la app", catalogScreen.estamosEnVentanaInicial());
    }

    @Step("Ir a la ventana de login")
    public void irALaVentanaDeLogin() {
        navBarScreen.clickMenu();
        catalogScreen.clickLogin();
    }

    @Step("Validar que los productos se han cargado")
    public void validarProductosCargados() {
        Assert.assertTrue("Los productos no se han cargado", catalogScreen.productosCargados());
    }

    @Step("Hacer clic en el producto {0}")
    public void clickProducto(String producto) {
        catalogScreen.clickProducto(producto);
    }
}
