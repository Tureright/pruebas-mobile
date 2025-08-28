package com.nttdata.screens;

import io.appium.java_client.MobileBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class MyDemoGaleriaScreen extends PageObject {

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"App logo and name\"]")
    private WebElement appTitle;

    @AndroidFindBy(xpath = "//androidx.recyclerview.widget.RecyclerView[@content-desc='Displays all products of catalog']/android.view.ViewGroup")
    private List<WebElement> productItemsList;


    public void clickProductImage(int productIndex) {
        int adjustedIndex = productIndex - 1;

        waitFor(ExpectedConditions.presenceOfAllElementsLocatedBy(
                MobileBy.xpath("//androidx.recyclerview.widget.RecyclerView[@content-desc='Displays all products of catalog']/android.view.ViewGroup")
        ));

        WebElement product = productItemsList.get(adjustedIndex);
        WebElement productImage = product.findElement(By.xpath(".//android.widget.ImageView"));
        waitFor(ExpectedConditions.elementToBeClickable(productImage));
        productImage.click();
    }

    public WebElement getAppTitle(){
        return this.appTitle;
    }

    public List<WebElement> getProductItemsList(){
        return this.productItemsList;
    }


}
