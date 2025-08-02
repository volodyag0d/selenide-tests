package tests.junit5.demoblaze.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class CartPage {
    private SelenideElement placeOrderBtn = $x("//button[@class='btn btn-success']");
    private SelenideElement nameField = $x("//input[@id='name']");
    private SelenideElement creditCardField = $x("//input[@id='card']");
    private SelenideElement purchaseBtn = $x("//button[@onclick='purchaseOrder()']");
    private SelenideElement successPurchase = $x("//div[@class='sweet-alert  showSweetAlert visible']");


    public CartPage clickPurchaseBtn(){
        purchaseBtn.click();
        return this;
    }


    public String toTextSuccessPurchase(){
        return successPurchase.getText();
    }

    public CartPage fillCreditCardField(int value){
        creditCardField.click();
        creditCardField.setValue(String.valueOf(value));
        return  this;
    }

    public CartPage fillNameField(String name){
        nameField.click();
        nameField.setValue(name);
        return this;
    }

    public CartPage openPlaceOrder(){
        placeOrderBtn.click();
        return this;
    }


}
