package com.nttdata.steps;

import com.nttdata.screens.SauceCatalogScreen;
import org.junit.Assert;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.core.Serenity.getDriver;

public class SauceLabsCatalogSteps {
    SauceCatalogScreen catalogScreen;

    public void validarVentanaInicial() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        Assert.assertTrue("No se encuentra en la ventana inicial de la app", catalogScreen.estamosEnVentanaInicial());
    }

    public void irALaVentanaDeLogin() {
        catalogScreen.clickMenu();
        catalogScreen.clickLogin();
    }

    public void validarProductosCargados() {
        Assert.assertTrue("Los productos no se han cargado", catalogScreen.productosCargados());
    }

    public void clickProducto(String producto) {
        catalogScreen.clickProducto(producto);
    }

    public void clickCarrito() {
        catalogScreen.clickCarrito();
    }
}
