package pages.Cucumber;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.text;
import org.openqa.selenium.By;

public class CartPage {
    private final SelenideElement pageTitle = $(By.className("title"));
    private final SelenideElement checkoutButton = $(By.id("checkout"));
    private final SelenideElement cartItem = $(By.className("cart_item"));

    public void verifyPageLoaded() {
        pageTitle.shouldBe(visible).shouldHave(text("Your Cart"));
    }

    public void verifyItemExists() {
        cartItem.shouldBe(visible);
    }

    public void proceedToCheckout() {
        checkoutButton.click();
    }
}