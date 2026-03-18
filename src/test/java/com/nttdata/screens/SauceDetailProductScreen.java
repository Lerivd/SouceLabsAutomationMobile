package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SauceDetailProductScreen extends PageObject {
//    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productHeightLightsTV")
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/rattingLL")
    private WebElement layRatting;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Increase item quantity\"]")
    private WebElement btnAddUnit;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement btnAddCart;

    public void scrollDown() {
        ((JavascriptExecutor) getDriver()).executeScript("mobile: scrollGesture",
                java.util.Map.of(
                        "left", 400,
                        "top", 900,
                        "width", 200,
                        "height", 400,
                        "direction", "down",
                        "percent", 0.5
                ));
    }

    public boolean estamosEnVentanaDetalleProducto() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(layRatting));
        return layRatting.isDisplayed();
    }

    public void aumentarUnidad() {
        scrollDown();
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(btnAddUnit));
        btnAddUnit.click();
    }

    public void clickAgregarCarrito() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(btnAddCart));
        btnAddCart.click();
    }
}
