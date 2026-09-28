package pages.NoCucumber;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ProductsPageNoCucumber {
    private final SelenideElement pageTitle = $(By.className("title"));
    private final SelenideElement cartBadge = $(By.className("shopping_cart_badge"));
    private final SelenideElement cartLink = $(By.className("shopping_cart_link"));

    public ProductsPageNoCucumber addProductToCart(int productIndex) {
        SelenideElement addButton = $$(By.className("btn_inventory")).get(productIndex);
        addButton.click();
        return this;
    }

    public ProductsPageNoCucumber verifyCartCount(int expectedCount) {
        cartBadge.shouldHave(com.codeborne.selenide.Condition.text(String.valueOf(expectedCount)));
        return this;
    }

    public CartPageNoCucumber goToCart() {
        cartLink.click();
        return new CartPageNoCucumber();
    }

    public boolean isOnProductsPage() {
        return pageTitle.isDisplayed() && pageTitle.getText().equals("Products");
    }
}
