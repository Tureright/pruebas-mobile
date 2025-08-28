package com.nttdata.steps;

import com.nttdata.screens.MyDemoCarritoScreen;
import com.nttdata.screens.MyDemoGaleriaScreen;
import com.nttdata.screens.MyDemoProductoScreen;
import org.junit.Assert;

public class MyDemoProductosSteps {

    MyDemoProductoScreen myDemoProductoScreen;
    MyDemoCarritoScreen myDemoCarritoScreen;


    public void increaseQuantity(int quantity) {
        myDemoProductoScreen.increaseQuantity(quantity);
        int actualQuantity = myDemoProductoScreen.getQuantity();
        Assert.assertEquals("La cantidad de productos debería ser "+quantity,quantity,actualQuantity);
    }


    public void addToCart() {
        myDemoProductoScreen.clickAddToCartButton();

    }

    public void goToCart() {
        myDemoProductoScreen.clickGoToCartButton();
        myDemoCarritoScreen.waitForScreenToLoad();

    }

    public double getExpectedPrice(){
        return myDemoProductoScreen.getPriceNumber(); //Aquí hay error (A veces si a veces no)
    }

    public void waitForScreenToLoad() {
        myDemoProductoScreen.waitForScreenToLoad();
    }
}
