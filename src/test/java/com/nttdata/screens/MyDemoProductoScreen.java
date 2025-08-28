package com.nttdata.screens;

import io.appium.java_client.MobileBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
public class MyDemoProductoScreen extends PageObject {
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Increase item quantity\"]")
    private List<WebElement> increaseButton;
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Tap to add product to cart\"]")
    private WebElement addToCartButton;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/noTV\"]")
    private WebElement quantityText;
    @AndroidFindBy(xpath = "//android.widget.RelativeLayout[@content-desc=\"View cart\"]")
    private WebElement goToCartButton;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/priceTV\"]")
    private WebElement priceText;

    public void increaseQuantity(int quantity){
        for(int i = 1; i < quantity; i++){

            waitFor(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    MobileBy.xpath("//android.widget.ImageView[@content-desc=\"Increase item quantity\"]")
            ));
            waitFor(ExpectedConditions.elementToBeClickable(increaseButton.get(0)));
            increaseButton.get(0).click();
        }
    }


    public int getQuantity(){
        return Integer.parseInt(this.quantityText.getText());
    }

    public void clickAddToCartButton(){
        waitFor(ExpectedConditions.elementToBeClickable(this.addToCartButton));
        this.addToCartButton.click();
    }

    public void clickGoToCartButton() {
        this.goToCartButton.click();
    }

    public double getPriceNumber() {
        waitFor(ExpectedConditions.visibilityOf(priceText));
        String rawText = this.priceText.getText();

        String numericText = rawText.replaceAll("[^\\d.]", "");

        return Double.parseDouble(numericText);
    }

    public void waitForScreenToLoad() {
        WebDriverWait wait = new WebDriverWait(getDriver(), 10);
        wait.until(ExpectedConditions.visibilityOf(priceText));
        wait.until(ExpectedConditions.visibilityOf(quantityText));
        wait.until(ExpectedConditions.visibilityOf(increaseButton.get(0)));
    }



}
