package tests.junit5.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import tests.junit5.saucedemo.BaseTest;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage extends BaseTest {

    private ElementsCollection addToCartBtn = $$x("//button[@class='btn btn_primary btn_small btn_inventory ']");
    private SelenideElement counterCartProducts = $x("//span[@class='shopping_cart_badge']");


    public int getCartProductCount(){
        String text = counterCartProducts.getText();
        return Integer.parseInt(text);
    }

    public MainPage addToCart(int numberProduct){
        addToCartBtn.get(numberProduct).click();
        return this;
    }
}
