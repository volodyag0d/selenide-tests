package tests.junit5.wildberries.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ItemPage {
    private WebDriver driver;

    private By itemHeaderName = By.xpath("//h1[@class='product-page__title']");
    private By itemPrice = By.xpath("//span[@class='price-block__price']");


    public ItemPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getItemName(){
        return driver.findElement(itemHeaderName).getText().toLowerCase();
    }

    public Integer getItemPrice(){
        String priceText = driver.findElement(itemPrice).getText();
       priceText = priceText.replaceAll("[^0-9.]", "");
       return Integer.parseInt(priceText);
    }
}
