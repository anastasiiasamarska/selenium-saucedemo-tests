package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    void noUsernameProvided() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openPage();
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        Assertions.assertEquals(
                "Epic sadface: Username is required",
                loginPage.getErrorMessage()
        );
    }

    @Test
    void noPasswordProvided() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openPage();
        loginPage.enterUsername("standard_user");
        loginPage.clickLogin();

        Assertions.assertEquals(
                "Epic sadface: Password is required",
                loginPage.getErrorMessage()
        );
    }

    @Test
    void wrongPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openPage();
        loginPage.login("standard_user", "wrong_password");

        Assertions.assertEquals(
                "Epic sadface: Username and password do not match any user in this service",
                loginPage.getErrorMessage()
        );
    }

    @Test
    void successfulLogin() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openPage();
        loginPage.login("standard_user", "secret_sauce");

        Assertions.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }
}

