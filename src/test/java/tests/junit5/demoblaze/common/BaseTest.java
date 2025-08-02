package tests.junit5.demoblaze.common;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {

    @BeforeEach
    public void setUp(){
        Configuration.timeout = 10000;
        Selenide.open("https://www.demoblaze.com/index.html");
    }
}
