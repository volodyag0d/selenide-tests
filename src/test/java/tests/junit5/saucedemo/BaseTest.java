package tests.junit5.saucedemo;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    private final SelenideElement usernameField = $x("//input[@placeholder='Username']");
    private SelenideElement passwordField = $x("//input[@placeholder='Password']");
    private SelenideElement loginBtn = $x("//input[@data-test='login-button']");

    @BeforeEach
    public void setUp(){
        open("https://www.saucedemo.com/");
        login("standard_user", "secret_sauce");
    }

    protected void login(String username, String password){
        usernameField.setValue(username);
        passwordField.setValue(password);
        loginBtn.click();
    }
}
