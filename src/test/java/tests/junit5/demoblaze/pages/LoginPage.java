package tests.junit5.demoblaze.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {
    private SelenideElement usernameField = $x("//input[@id='loginusername']");
    private SelenideElement loginField = $x("//input[@id='loginpassword']");
    private SelenideElement loginBtn = $x("//button[text()='Log in']");
    private SelenideElement closeBtn = $x("(//div[@class='modal-footer']//button[@data-dismiss='modal'])[3]");


    public LoginPage pressLoginBtn(){
        loginBtn.click();
        return this;
    }

    public LoginPage enterPasswordField(String password){
        loginField.click();
        loginField.setValue(password);
        return this;
    }

    public LoginPage enterUsernameField(String username){
        usernameField.click();
        usernameField.setValue(username);
        return this;
    }

}
