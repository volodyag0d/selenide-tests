package tests.junit5.wildberries.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultPage {
    private WebDriver driver;

    private By allFiltersBtn = By.xpath("//button[@class='dropdown-filter__btn dropdown-filter__btn--all']");
    private By endPricceField = By.xpath("//input[@name='endN']");
    private By startPricceField = By.xpath("//input[@name='startN']");
    private By applyFilterBtn = By.xpath("//button[@class='filters-desktop__btn-main btn-main']");
    private By items = By.xpath("//div[@class='product-card-list']//article");


    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openItem(){
        driver.findElements(items).get(0).click();
    }

    public void openFilters(){
        driver.findElement(allFiltersBtn).click();
    }

    public void applyFilters(){
        driver.findElement(applyFilterBtn).click();
    }

    public void setMinPrice(Integer minValue){
        driver.findElement(startPricceField).clear();
        driver.findElement(startPricceField).sendKeys(String.valueOf(minValue));
    }

    public void setMaxPrice(Integer maxValue){
        driver.findElement(endPricceField).clear();
        driver.findElement(endPricceField).sendKeys(String.valueOf(maxValue));
    }

}
