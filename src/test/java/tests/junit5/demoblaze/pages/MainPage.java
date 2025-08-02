package tests.junit5.demoblaze.pages;

import com.codeborne.selenide.*;
import org.example.Main;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
    private ElementsCollection products = $$x("//a[@class='hrefch']");
    private ElementsCollection categoriesBtn = $$x("//a[@id='itemc']");
    private SelenideElement loginBtn = $x("//a[@id='login2']");
    private SelenideElement authedUsername = $x("//a[@id='nameofuser']");
    private SelenideElement cartBtn = $x("//a[@id='cartur']");
    private SelenideElement signUpMainPageBtn = $x("//a[@data-target='#signInModal']");
    private SelenideElement usernameSignUpField = $x("//input[@id='sign-username']");
    private SelenideElement passwordSignUpField = $x("//input[@id='sign-password']");
    private SelenideElement signUpWindowBtn = $x("//button[@onclick='register()']");

    public MainPage createUser(){
        signUpWindowBtn.click();
        return this;
    }

    public MainPage fillPasswordSignUp(String password){
        usernameSignUpField.click();
        usernameSignUpField.setValue(password);
        return this;
    }

    public MainPage fillUsernameSignUp(String username){
        usernameSignUpField.click();
        usernameSignUpField.setValue(username);
        return this;
    }

    public MainPage openSignUp(){
        signUpMainPageBtn.click();
        return this;
    }

    public void openCart(){
        cartBtn.click();
    }

    public String getUsername(){
        return authedUsername.getText();
    }

    public void clickLoginBtn(){
        loginBtn.click();
    }

    public MainPage openProduct(){
        products.first().click();
        return this;
    }



    public MainPage selectCategory(String nameCategory){
        categoriesBtn.findBy(Condition.text(nameCategory)).click();
        Selenide.sleep(2000);  //МОЖНО ЛИ ТАК ДЕЛАТЬ??
        return this;
    }

}
