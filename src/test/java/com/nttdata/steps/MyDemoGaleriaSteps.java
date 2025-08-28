package com.nttdata.steps;

import com.nttdata.screens.MyDemoGaleriaScreen;
import com.nttdata.screens.MyDemoProductoScreen;
import org.junit.Assert;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MyDemoGaleriaSteps {

    private MyDemoGaleriaScreen myDemoGaleriaScreen;
    private MyDemoProductoScreen myDemoProductoScreen;

    public void validateAppIsOpen() {
        boolean isVisible = myDemoGaleriaScreen.getAppTitle().isDisplayed();
        Assert.assertTrue("Debe mostrarse el título de la página",isVisible);
    }

    public void selectProduct(String productName){
        int productIndex = getProductIndex(productName);
        myDemoGaleriaScreen.clickProductImage(productIndex);
        // Nos aseguramos de que todos los elementos de la siguiente página estén cargados
        myDemoProductoScreen.waitForScreenToLoad();

    }

    public void validateProductsAreDisplayed() {
        List<WebElement> products = myDemoGaleriaScreen.getProductItemsList();
        Assert.assertFalse("La lista de productos no debe estar vacía", products.isEmpty());
    }



    private int getProductIndex(String productName) {
        String normalizedProductName = productName.trim().toLowerCase();

        if (normalizedProductName.contains("backpack")) {
            return 1;
        } else if (normalizedProductName.contains("bike")) {
            return 2;
        } else if (normalizedProductName.contains("bolt")) {
            return 3;
        } else if (normalizedProductName.contains("fleece")) {
            return 4;
        } else if (normalizedProductName.contains("onesie")) {
            return 5;
        } else if (normalizedProductName.contains("allthethings") || normalizedProductName.contains("t-shirt") || normalizedProductName.contains("tshirt")) {
            return 6;
        } else {
            throw new IllegalArgumentException("Producto no reconocido: " + productName);
        }
    }
}
