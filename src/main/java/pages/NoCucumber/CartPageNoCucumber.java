package pages.NoCucumber;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class CartPageNoCucumber {
    private final SelenideElement pageTitle = $(By.className("title"));
    private final SelenideElement checkoutButton = $(By.id("checkout"));
    private final SelenideElement cartItem = $(By.className("cart_item"));

    public CartPageNoCucumber verifyCartItemExists() {
        cartItem.shouldBe(com.codeborne.selenide.Condition.visible);
        return this;
    }

    public CheckoutPageNoCucumber proceedToCheckout() {
        checkoutButton.click();
        return new CheckoutPageNoCucumber();
    }

    public boolean isOnCartPage() {
        return pageTitle.isDisplayed() && pageTitle.getText().equals("Your Cart");
    }
}
