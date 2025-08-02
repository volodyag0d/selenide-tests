package tests.junit5.wildberries;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tests.junit5.wildberries.pages.ItemPage;
import tests.junit5.wildberries.pages.MainPage;
import tests.junit5.wildberries.pages.SearchResultPage;

import javax.sound.midi.Soundbank;

public class WbFilterTests extends BaseTest{
    @Test
    public void searchResultTest(){
        String expectedItem = "iPhone";
        Integer expectedMinPrice = 36000;
        Integer expectedMaxPrice = 60000;

        MainPage mainPage = new MainPage(driver);
        mainPage.searchItem(expectedItem);

        SearchResultPage resultPage = new SearchResultPage(driver);
        resultPage.openFilters();
        resultPage.setMinPrice(expectedMinPrice);
        resultPage.setMaxPrice(expectedMaxPrice);
        resultPage.applyFilters();
        resultPage.openItem();

        ItemPage itemPage = new ItemPage(driver);
        String actualName = itemPage.getItemName();
        Integer actualPrice = itemPage.getItemPrice();

        Assertions.assertTrue(actualName.toLowerCase().contains(expectedItem.toLowerCase()));
        Assertions.assertTrue(actualPrice >= expectedMinPrice && actualPrice <= expectedMaxPrice);

    }
}
