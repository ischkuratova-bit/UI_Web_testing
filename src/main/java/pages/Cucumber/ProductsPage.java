package pages.Cucumber;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.text;
import org.openqa.selenium.By;

public class ProductsPage {
    private final SelenideElement pageTitle = $(By.className("title"));
    private final SelenideElement cartBadge = $(By.className("shopping_cart_badge"));
    private final SelenideElement cartLink = $(By.className("shopping_cart_link"));

    public void verifyPageLoaded() {
        pageTitle.shouldBe(visible).shouldHave(text("Products"));
    }

    public void addFirstProductToCart() {
        // Находим первую кнопку "Add to cart"
        $$(By.className("btn_inventory")).first().click();
    }

    public void verifyCartCount(int expectedCount) {
        cartBadge.shouldBe(visible).shouldHave(text(String.valueOf(expectedCount)));
    }

    public void goToCart() {
        cartLink.click();
    }
}