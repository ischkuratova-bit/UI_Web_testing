package tests.NoCucumber;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.NoCucumber.LoginPageNoCucumber;
import pages.NoCucumber.ProductsPageNoCucumber;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Успешный вход в систему с валидными учетными данными")
    public void testSuccessfulLogin() {
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.loginAsStandardUser();

        ProductsPageNoCucumber productsPage = new ProductsPageNoCucumber();
        assertTrue(productsPage.isOnProductsPage(),
                "Должен произойти переход на страницу товаров после успешного входа");
    }

    @Test
    @DisplayName("Неудачная попытка входа с неверным паролем")
    public void testLoginWithInvalidPassword() {
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.login("standard_user", "wrong_password");

        loginPage.verifyErrorMessage("Epic sadface: Username and password do not match any user in this service");
        assertTrue(loginPage.isOnLoginPage(),
                "Пользователь должен оставаться на странице входа");
    }

    @Test
    @DisplayName("Неудачная попытка входа с пустым именем пользователя")
    public void testLoginWithEmptyUsername() {
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.login("", "secret_sauce");

        loginPage.verifyErrorMessage("Epic sadface: Username is required");
    }

    @Test
    @DisplayName("Неудачная попытка входа с пустым паролем")
    public void testLoginWithEmptyPassword() {
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.login("standard_user", "");

        loginPage.verifyErrorMessage("Epic sadface: Password is required");
    }
}
