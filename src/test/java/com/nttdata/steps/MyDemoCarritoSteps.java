package com.nttdata.steps;

import com.nttdata.screens.MyDemoCarritoScreen;
import org.junit.Assert;

public class MyDemoCarritoSteps {
    private MyDemoCarritoScreen myDemoCarritoScreen;

    public void validateInitialConditions(int expectedQuantity, double expectedPrice) {
        int actualQuantity = myDemoCarritoScreen.getQuantity();
        System.out.println("Pase quantity");
        double actualPrice = myDemoCarritoScreen.getPrice();
        System.out.println("Antes de Assertions");
        Assert.assertEquals("La cantidad inicial debería ser " + expectedQuantity, expectedQuantity, actualQuantity);
        Assert.assertEquals("El precio inicial debería ser: " + expectedPrice, expectedPrice, actualPrice, 0.05);

    }

}
