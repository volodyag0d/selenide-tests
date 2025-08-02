package tests.junit5.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class CartPage {
    private ElementsCollection cartProduct = $$x("//div[@class='cart_item_label']");
    private SelenideElement cartCounter = $x("//span[@class='shopping_cart_badge']");
    private SelenideElement removeBtn = $x("//button[@id='remove-sauce-labs-backpack']");
    private SelenideElement cartBtn = $x("//a[@class='shopping_cart_link']");

    public CartPage openCart(){
        cartBtn.click();
        return this;
    }

    public CartPage removeProduct(){
        removeBtn.click();
        return this;
    }

    public int getCartProductCount(){
        if (cartCounter.exists()) {
            return Integer.parseInt(cartCounter.getText());
        } else if (cartProduct.isEmpty()) {
            return 0;
        } else {
            return cartProduct.size();
        }
    }
}
