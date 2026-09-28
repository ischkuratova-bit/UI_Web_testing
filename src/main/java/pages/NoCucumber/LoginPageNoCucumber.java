package pages.NoCucumber;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;
public class LoginPageNoCucumber {
    private final SelenideElement usernameInput = $(By.id("user-name"));
    private final SelenideElement passwordInput = $(By.id("password"));
    private final SelenideElement loginButton = $(By.id("login-button"));
    private final SelenideElement errorMessage = $(By.cssSelector("[data-test='error']"));

    public void open() {
        com.codeborne.selenide.Selenide.open("https://www.saucedemo.com/");
    }

    public void login(String username, String password) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        loginButton.click();
    }

    public void loginAsStandardUser() {
        login("standard_user", "secret_sauce");
    }

    public LoginPageNoCucumber verifyErrorMessage(String expectedMessage) {
        errorMessage.shouldBe(com.codeborne.selenide.Condition.visible)
                .shouldHave(com.codeborne.selenide.Condition.text(expectedMessage));
        return this;
    }

    public  boolean isOnLoginPage() {
        return loginButton.isDisplayed();
    }
}
