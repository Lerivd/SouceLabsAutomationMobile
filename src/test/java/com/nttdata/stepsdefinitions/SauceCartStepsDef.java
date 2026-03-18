package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceCartSteps;
import com.nttdata.steps.SauceDetailProductSteps;
import com.nttdata.steps.SauceLabsCatalogSteps;
import com.nttdata.steps.SuaceLabsLoginSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class SauceCartStepsDef {
    // Agregamos los steps por donde pasara el flujo
    @Steps
    SauceLabsCatalogSteps catalogSteps;

    @Steps
    SauceDetailProductSteps detailProductSteps;

    @Steps
    SauceCartSteps cartSteps;

    @Given("estoy en la aplicacion de Sauce Labs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        catalogSteps.validarVentanaInicial();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        catalogSteps.validarProductosCargados();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(int unidades, String producto) {
        catalogSteps.clickProducto(producto);
        detailProductSteps.validarVentanaDetalle();
        detailProductSteps.agregarUnidades(unidades);
        detailProductSteps.agregarCarrito();
        catalogSteps.clickCarrito();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        cartSteps.validarCarritoActualizado();
    }
}
