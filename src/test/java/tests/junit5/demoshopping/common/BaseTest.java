package tests.junit5.demoshopping.common;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {

    @BeforeEach
    public void setUp(){
        Selenide.open("https://demoshopping.ru/");

    }
}
