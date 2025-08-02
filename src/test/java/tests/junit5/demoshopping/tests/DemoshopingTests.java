package tests.junit5.demoshopping.tests;

import org.junit.jupiter.api.Test;
import tests.junit5.demoshopping.common.BaseTest;
import tests.junit5.demoshopping.pages.CatalogPage;

public class DemoshopingTests extends BaseTest {

    @Test
    public void filterTest(){
        String category = "Laptops";
        String manufacture = "Apple";
        int maxPrice = 1000;
        int minPrice = 200;

        CatalogPage mainPage = new CatalogPage();
        mainPage.selectCategory(category)
                .selectManufacture(manufacture)
                .setMaxPrice(maxPrice)
                .setMinPrice(minPrice)
                .applyFilters()
                .verifyOnlyCategoryDisplayed(category);
    }

    @Test
    public void sortingBy(){
        String sortingMethod = "Цена по возрастанию";

        CatalogPage mainPage = new CatalogPage();
        mainPage.selectSorting(sortingMethod);
    }
}
