package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SauceCatalogScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement btnMenu;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Log In\"]")
    private WebElement btnLogin;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement lblTitleCatalog;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productRV")
    private WebElement arrayProducts;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartIV")
    private WebElement btnToCart;

    public void clickMenu() {
        btnMenu.click();
    }

    public void clickLogin() {
        btnLogin.click();
    }

    public boolean estamosEnVentanaInicial() {
        return lblTitleCatalog.isDisplayed();
    }

    public boolean productosCargados() {
        return arrayProducts.isDisplayed();
    }

    public void clickProducto(String producto) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//android.widget.ImageView[@content-desc='" + producto + "']"))).click();
    }

    public void clickCarrito() {
        btnToCart.click();
    }
}
