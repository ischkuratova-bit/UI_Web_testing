package tests.NoCucumber;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.NoCucumber.CartPageNoCucumber;
import pages.NoCucumber.CheckoutPageNoCucumber;
import pages.NoCucumber.LoginPageNoCucumber;
import pages.NoCucumber.ProductsPageNoCucumber;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckoutTest extends BaseTest {
    @Test
    @DisplayName("Полный цикл покупки: от добавления товара до завершения заказа")
    public void testCompletePurchaseFlow() {
        // Вход в систему
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.loginAsStandardUser();

        // Добавление товара в корзину
        ProductsPageNoCucumber productsPage = new ProductsPageNoCucumber();
        assertTrue(productsPage.isOnProductsPage(), "Должна открыться страница товаров");
        productsPage.addProductToCart(0)
                .verifyCartCount(1);

        // Переход в корзину
        CartPageNoCucumber cartPage = productsPage.goToCart();
        assertTrue(cartPage.isOnCartPage(), "Должна открыться страница корзины");
        cartPage.verifyCartItemExists();

        // Оформление заказа
        CheckoutPageNoCucumber checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.fillCheckoutForm("John", "Doe", "12345")
                .continueCheckout()
                .finishCheckout();

        // Проверка завершения заказа
        assertTrue(checkoutPage.isOrderComplete(),
                "Заказ должен быть успешно завершен");
    }

    @Test
    @DisplayName("Добавление нескольких товаров в корзину")
    public void testAddMultipleProductsToCart() {
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.loginAsStandardUser();

        ProductsPageNoCucumber productsPage = new ProductsPageNoCucumber();
        productsPage.addProductToCart(0)
                .addProductToCart(1)
                .addProductToCart(2)
                .verifyCartCount(3);
    }

    @Test
    @DisplayName("Попытка оформления заказа без заполнения обязательных полей")
    public void testCheckoutWithEmptyFields() {
        // Вход и добавление товара
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.loginAsStandardUser();

        ProductsPageNoCucumber productsPage = new ProductsPageNoCucumber();
        productsPage.addProductToCart(0);
        CartPageNoCucumber cartPage = productsPage.goToCart();

        // Попытка оформления без данных
        CheckoutPageNoCucumber checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.continueCheckout()
                       .verifyErrorMessage("Error: First Name is required");
    }
    @Test
    @DisplayName("Попытка оформления заказа только с именем")
    public void testCheckoutWithOnlyFirstName() {
        LoginPageNoCucumber loginPage = new LoginPageNoCucumber();
        loginPage.open();
        loginPage.loginAsStandardUser();

        ProductsPageNoCucumber productsPage = new ProductsPageNoCucumber();
        productsPage.addProductToCart(0);
        CartPageNoCucumber cartPage = productsPage.goToCart();

        CheckoutPageNoCucumber checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.fillCheckoutForm("John", "", "")
                .continueCheckout()
                .verifyErrorMessage("Error: Last Name is required");
    }

}
