package tests.junit5.saucedemo.tests;

import org.checkerframework.checker.units.qual.C;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tests.junit5.saucedemo.BaseTest;
import tests.junit5.saucedemo.pages.CartPage;
import tests.junit5.saucedemo.pages.MainPage;

public class SaucedemoTests extends BaseTest {

    @Test
    public void addToCartTest(){
        int numberProduct = 0;
        int expectedCartProduct = 1;

        MainPage mainPage = new MainPage();
        mainPage.addToCart(numberProduct);

        Assertions.assertEquals(expectedCartProduct, mainPage.getCartProductCount());
    }

    @Test
    public void removeFromCartTest(){
        int numberProduct = 0;
        int expectedCartCount = 0;

        MainPage mainPage = new MainPage();
        mainPage.addToCart(numberProduct);

        CartPage cartPage = new CartPage();
        cartPage.openCart()
                .removeProduct();
        Assertions.assertEquals(expectedCartCount, cartPage.getCartProductCount());
    }
}
