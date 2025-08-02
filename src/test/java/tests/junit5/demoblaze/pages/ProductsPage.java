package tests.junit5.demoblaze.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductsPage {

    private SelenideElement addToCartBtn = $x("//a[text()='Add to cart']");
    private ElementsCollection categoriesBtn = $$x("//a[@id='itemc']");
    private SelenideElement descriptionProduct = $x("//div[@id='more-information']//p");

    public String getProductDescription(){
        return descriptionProduct.getText();
    }

    public ProductsPage addToCart(){
        addToCartBtn.click();
        return this;
    }


    public void verifyAlertMessage(String expectedMessage) {
        String alertText = switchTo().alert().getText();
        assertTrue(alertText.contains(expectedMessage));
        switchTo().alert().accept();
    }
}
