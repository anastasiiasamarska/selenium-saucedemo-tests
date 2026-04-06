package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;

public class ProductTest extends BaseTest {

    @Test
    void addItemVerifyAndRemoveItem() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openPage();
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assertions.assertEquals(
                "Sauce Labs Backpack",
                cartPage.getItemName()
        );

        cartPage.removeBackPackItem();
    }
}