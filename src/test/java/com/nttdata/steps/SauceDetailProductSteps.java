package com.nttdata.steps;

import com.nttdata.screens.SauceDetailProductScreen;
import net.serenitybdd.annotations.Step;
import org.junit.Assert;

public class SauceDetailProductSteps {

    SauceDetailProductScreen detailProductScreen;

    @Step("Validar que se encuentra en el detalle del producto")
    public void validarVentanaDetalle() {
        Assert.assertTrue("No se encuentra la pantalla de detalle de producto",
                detailProductScreen.estamosEnVentanaDetalleProducto()
        );
    }

    @Step("Agregar {0} unidades al carrito")
    public void agregarUnidades(int unidades) {
        for (int i = 1; i < unidades; i++) {
            detailProductScreen.aumentarUnidad();
        }
    }

    @Step("Agregar al carrito")
    public void agregarCarrito() {
        detailProductScreen.clickAgregarCarrito();
    }
}
