package tests.junit5.demoshopping.pages;
import static com.codeborne.selenide.CollectionCondition.empty;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

public class CatalogPage {

    private SelenideElement minPriceField = $x("//input[@id='min-price']");
    private SelenideElement maxPriceField = $x("//input[@id='max-price']");
    private SelenideElement categoryDropdown = $x("//select[@id='category']");
    private SelenideElement manufacturersDropdown = $x("//select[@id='manufacturer']");
    private SelenideElement applyFiltersBtn = $x("//button[@id='apply-filters']");
    private SelenideElement sortDropdown = $x("//select[@id='sort-order']");
    private final String categoryLocator = "//p[contains(text(), 'Категория: %s')]";



    public void verifyOnlyCategoryDisplayed(String expectedCategory) {
        $$x(String.format(categoryLocator, expectedCategory))
                .shouldHave(sizeGreaterThan(0));

        $$x("//p[contains(text(), 'Категория:')][not(contains(text(), '" + expectedCategory + "'))]")
                .shouldBe(empty);
    }


    public CatalogPage selectSorting(String value){
        sortDropdown.selectOptionContainingText(value);
        return this;
    }

    public CatalogPage applyFilters(){
        applyFiltersBtn.click();
        return this;
    }

    public CatalogPage setMinPrice(int minValue){
        minPriceField.click();
        minPriceField.setValue(String.valueOf(minValue));
        return this;
    }

    public CatalogPage setMaxPrice(int maxValue){
        maxPriceField.click();
        maxPriceField.setValue(String.valueOf(maxValue));
        return this;
    }

    public CatalogPage selectCategory(String value) {
        categoryDropdown.selectOptionContainingText(value);
        return this;
    }

    public CatalogPage selectManufacture(String value){
        manufacturersDropdown.selectOptionContainingText(value);
        return this;
    }
}
