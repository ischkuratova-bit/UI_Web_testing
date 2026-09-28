package tests;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Cucumber.CartPage;
import pages.Cucumber.CheckoutPage;
import pages.Cucumber.LoginPage;
import pages.Cucumber.ProductsPage;

public class SauceDemoSteps {
    private final String baseUrl = System.getProperty("testUrl", "https://www.saucedemo.com/");
    private final LoginPage loginPage = new LoginPage();
    private final ProductsPage productsPage = new ProductsPage();
    private final CartPage cartPage = new CartPage();
    private final CheckoutPage checkoutPage = new CheckoutPage();

    @Given("пользователь находится на странице входа")
    public void userIsOnLoginPage() {
        loginPage.open(baseUrl);
    }
    @When("пользователь вводит логин {string} и пароль {string}")
    public void userEntersCredentials(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("пользователь успешно переходит на страницу товаров")
    public void userIsRedirectedToProductsPage() {
        productsPage.verifyPageLoaded();
    }

    @Then("появляется сообщение об ошибке {string}")
    public void errorMessageIsDisplayed(String expectedError) {
        loginPage.verifyErrorMessage(expectedError);
    }

    @When("пользователь добавляет первый товар в корзину")
    public void userAddsFirstProductToCart() {
        productsPage.addFirstProductToCart();
    }

    @Then("счетчик корзины увеличивается до {int}")
    public void cartCountIncreasesTo(int expectedCount) {
        productsPage.verifyCartCount(expectedCount);
    }

    @When("пользователь переходит в корзину")
    public void userGoesToCart() {
        productsPage.goToCart();
        cartPage.verifyPageLoaded();
    }

    @When("пользователь нажимает кнопку оформления заказа")
    public void userClicksCheckout() {
        cartPage.proceedToCheckout();
    }

    @When("пользователь заполняет форму данными: имя {string}, фамилия {string}, индекс {string}")
    public void userFillsCheckoutForm(String firstName, String lastName, String postalCode) {
        checkoutPage.fillInfo(firstName, lastName, postalCode);
    }

    @When("пользователь нажимает кнопку Continue")
    public void userClicksContinue() {
        checkoutPage.clickContinue();
    }
    @Then("появляется сообщение об ошибке оформления {string}")
    public void checkoutErrorMessageIsDisplayed(String expectedError) {
        checkoutPage.verifyErrorMessage(expectedError);
    }

    @When("пользователь нажимает кнопку Finish")
    public void userClicksFinish() {
        checkoutPage.clickFinish();
    }

    @Then("отображается сообщение об успешном завершении заказа")
    public void orderIsCompletedSuccessfully() {
        checkoutPage.verifyOrderComplete();
    }
}
