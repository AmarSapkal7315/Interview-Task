package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class InventoryPage extends BasePage {

    public InventoryPage() {
        PageFactory.initElements(driver, this);
    }

    public void addItemToCart(String itemName) {

        driver.findElement(
                By.xpath("//div[text()='" + itemName +
                        "']/ancestor::div[@class='inventory_item']//button"))
                .click();
    }
}