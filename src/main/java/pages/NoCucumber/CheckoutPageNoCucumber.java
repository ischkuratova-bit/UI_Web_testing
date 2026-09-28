package pages.NoCucumber;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class CheckoutPageNoCucumber {
    private final SelenideElement firstNameInput = $(By.id("first-name"));
    private final SelenideElement lastNameInput = $(By.id("last-name"));
    private final SelenideElement postalCodeInput = $(By.id("postal-code"));
    private final SelenideElement continueButton = $(By.id("continue"));
    private final SelenideElement finishButton = $(By.id("finish"));
    private final SelenideElement errorMessage = $(By.cssSelector("[data-test='error']"));
    private final SelenideElement completeHeader = $(By.className("complete-header"));

    public CheckoutPageNoCucumber fillCheckoutForm(String firstName, String lastName, String postalCode) {
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        postalCodeInput.setValue(postalCode);
        return this;
    }

    public CheckoutPageNoCucumber continueCheckout() {
        continueButton.click();
        return this;
    }

    public CheckoutPageNoCucumber finishCheckout() {
        finishButton.click();
        return this;
    }

    public CheckoutPageNoCucumber verifyErrorMessage(String expectedMessage) {
        errorMessage.shouldBe(visible)
                .shouldHave(com.codeborne.selenide.Condition.text(expectedMessage));
        return this;
    }

    public boolean isOrderComplete() {
        return completeHeader.isDisplayed() &&
                completeHeader.getText().equals("Thank you for your order!");
    }
}
