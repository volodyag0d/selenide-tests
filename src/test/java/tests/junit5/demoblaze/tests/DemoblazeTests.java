package tests.junit5.demoblaze.tests;


import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import groovyjarjarantlr4.v4.codegen.model.SrcOp;
import org.checkerframework.checker.units.qual.C;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tests.junit5.demoblaze.common.BaseTest;
import tests.junit5.demoblaze.pages.CartPage;
import tests.junit5.demoblaze.pages.LoginPage;
import tests.junit5.demoblaze.pages.MainPage;
import tests.junit5.demoblaze.pages.ProductsPage;

public class DemoblazeTests extends BaseTest {



    @Test
    public void addToCartTest(){
        String expectedMessage = "Product added";

        MainPage mainPage = new MainPage();
        ProductsPage productsPage = new ProductsPage();

        mainPage.openProduct();
        productsPage.addToCart().verifyAlertMessage(expectedMessage);
    }


    @Test
    public void placeOrderSuccessTest(){
        String name = "Cristiano Ronaldo";
        int creditCard = 123123123;
        String expectedSuccessMessage = "Thank you for your purchase!";

        MainPage mainPage = new MainPage();
        mainPage.openCart();

        CartPage cartPage = new CartPage();
        cartPage.openPlaceOrder()
                .fillNameField(name)
                .fillCreditCardField(creditCard)
                .clickPurchaseBtn();
        Assertions.assertTrue(cartPage.toTextSuccessPurchase().contains(expectedSuccessMessage));
    }

    @Test
    public void placeOrderNegativeTest(){
        String expectedMessage = "Please fill out Name and Creditcard";

        MainPage mainPage = new MainPage();
        mainPage.openCart();

        CartPage cartPage = new CartPage();
        cartPage.openPlaceOrder()
                .clickPurchaseBtn();

        ProductsPage productsPage = new ProductsPage();
        productsPage.verifyAlertMessage(expectedMessage);  //Надо ли убрать этот метод в util класс какой нибудь?
    }


    @Test
    public void selectCategoryTest() {
        String nameCategory = "Laptops";
        MainPage mainPage = new MainPage();
        mainPage.selectCategory(nameCategory); //ПЕРЕЙДИ В ЭТОТ МЕТОД
        mainPage.openProduct();

        ProductsPage productsPage = new ProductsPage();
        Assertions.assertTrue(productsPage.getProductDescription().contains("laptop")); /*ХЗ как мне перменную сюда сделать. Либо преобразовывать "Laptops,
                                                                                         Либо создавать новую переменную "laptop", но тогда у нас будет
                                                                                         практически две одинаковых переменных ("Laptops" и "laptop")*/
    }

    @Test
    public void authNegativeTest(){       //ПИШУТ ЛИ NEGATIVE?
        String username = "Ronaldo";
        String password = "Siuuu";
        String expectedAlertMessage = "Wrong password";
        MainPage mainPage = new MainPage();
        mainPage.clickLoginBtn();

        LoginPage loginPage = new LoginPage();
        loginPage.enterUsernameField(username)    //Первый раз тест не сработал т.к. страница пока прогружалась логин не успел ввестись, ввелся только пароль
                 .enterPasswordField(password)
                 .pressLoginBtn();

        ProductsPage productsPage = new ProductsPage();
        productsPage.verifyAlertMessage(expectedAlertMessage);
    }

    /* Вообще, этот тест (выше) негативный на пароль. При неве  рном логине пишется другое в Alert, надо ли делать тест на логин негативный? */

    @Test
    public void authTest(){
        String username = "123123";
        String password = "123123";

        MainPage mainPage = new MainPage();
        mainPage.clickLoginBtn();

        LoginPage loginPage = new LoginPage();
        loginPage.enterUsernameField(username)
                 .enterPasswordField(password)
                 .pressLoginBtn();
        Selenide.sleep(2000);   //Опять же вопрос такой же как в методе выше (selectCategory)
        Assertions.assertTrue(mainPage.getUsername().contains(username));
    }

    @Test
    public void signUpTest(){                      //Можно сделаь такой же тест, только негативный
        String username = "BountyHunter";
        String password = "123123123";
        String expectedMessage = "Sign up successful";

        MainPage mainPage = new MainPage();
        mainPage.openSignUp()
                .fillUsernameSignUp(username)
                .fillPasswordSignUp(password)
                .createUser();

        ProductsPage productsPage = new ProductsPage();
        productsPage.verifyAlertMessage(expectedMessage);
    }
}
