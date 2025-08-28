package com.nttdata.stepsdefinitions;

import com.nttdata.steps.MyDemoCarritoSteps;
import com.nttdata.steps.MyDemoGaleriaSteps;
import com.nttdata.steps.MyDemoProductosSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class MyDemoAppStepDef {
    @Steps
    MyDemoGaleriaSteps myDemoGaleriaSteps;
    @Steps
    MyDemoProductosSteps myDemoProductosSteps;
    @Steps
    MyDemoCarritoSteps myDemoCarritoSteps;
    private int expectedQuantity;
    private double expectedPrice;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        myDemoGaleriaSteps.validateAppIsOpen();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        myDemoGaleriaSteps.validateProductsAreDisplayed();
    }

    @When("agrego {string} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(String cantidad, String producto) {
        this.expectedQuantity = Integer.parseInt(cantidad);

        myDemoGaleriaSteps.selectProduct(producto);
        System.out.println("Select product done");
        this.expectedPrice = myDemoProductosSteps.getExpectedPrice();
        System.out.println("GetExpectedPrice done");
        myDemoProductosSteps.increaseQuantity(this.expectedQuantity);
        myDemoProductosSteps.addToCart();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        myDemoProductosSteps.goToCart();
        System.out.println("Entre al carrito");
        myDemoCarritoSteps.validateInitialConditions(this.expectedQuantity, this.expectedPrice);

    }

}
