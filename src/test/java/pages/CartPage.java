package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    By backpackItem = By.className("inventory_item_name");
    By removeBackItemButton = By.id("remove-sauce-labs-backpack");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getItemName() {
        return driver.findElement(backpackItem).getText();
    }

    public void removeBackPackItem() {
        driver.findElement(removeBackItemButton).click();
    }
}