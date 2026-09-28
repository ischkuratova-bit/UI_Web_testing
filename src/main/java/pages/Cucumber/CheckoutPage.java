package pages.Cucumber;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.text;
import org.openqa.selenium.By;

public class CheckoutPage {
    private final SelenideElement firstNameInput = $(By.id("first-name"));
    private final SelenideElement lastNameInput = $(By.id("last-name"));
    private final SelenideElement postalCodeInput = $(By.id("postal-code"));
    private final SelenideElement continueButton = $(By.id("continue"));
    private final SelenideElement finishButton = $(By.id("finish"));
    private final SelenideElement errorMessage = $(By.cssSelector("[data-test='error']"));
    private final SelenideElement completeHeader = $(By.className("complete-header"));

    public void fillInfo(String firstName, String lastName, String postalCode) {
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        postalCodeInput.setValue(postalCode);
    }

    public void clickContinue() {
        continueButton.click();
    }

    public void clickFinish() {
        finishButton.click();
    }

    public void verifyErrorMessage(String expectedText) {
        errorMessage.shouldBe(visible).shouldHave(text(expectedText));
    }

    public void verifyOrderComplete() {
        completeHeader.shouldBe(visible).shouldHave(text("Thank you for your order!"));
    }
}
