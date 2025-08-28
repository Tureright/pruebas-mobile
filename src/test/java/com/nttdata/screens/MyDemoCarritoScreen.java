package com.nttdata.screens;

import io.appium.java_client.MobileBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
public class MyDemoCarritoScreen extends PageObject {
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/noTV\"]")
    private WebElement quantityText;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/priceTV\"]")
    private WebElement priceText;
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Increase item quantity\"]")
    private List<WebElement> addQuantityButton;
    public int getQuantity() {
        return Integer.parseInt(quantityText.getText());
    }

    public double getPrice() {
        String rawText = this.priceText.getText();

        String numericText = rawText.replaceAll("[^\\d.]", "");

        return Double.parseDouble(numericText);
    }

    public void waitForScreenToLoad() {
        WebDriverWait wait = new WebDriverWait(getDriver(), 10);
        wait.until(ExpectedConditions.visibilityOf(priceText));
        wait.until(ExpectedConditions.visibilityOf(quantityText));
        wait.until(ExpectedConditions.visibilityOf(addQuantityButton.get(0)));
    }

}
