package com.nttdata.steps;

import com.nttdata.screens.SauceDetailProductScreen;
import org.junit.Assert;

public class SauceDetailProductSteps {

    SauceDetailProductScreen detailProductScreen;

    public void validarVentanaDetalle() {
        Assert.assertTrue("No se encuentra la pantalla de detalle de producto",
                detailProductScreen.estamosEnVentanaDetalleProducto()
        );
    }

    public void agregarUnidades(int unidades) {
        for (int i = 1; i < unidades; i++) {
            detailProductScreen.aumentarUnidad();
        }
    }

    public void agregarCarrito() {
        detailProductScreen.clickAgregarCarrito();
    }
}
