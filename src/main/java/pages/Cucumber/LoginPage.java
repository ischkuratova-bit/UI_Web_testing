package pages.Cucumber;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.text;
import org.openqa.selenium.By;

public class LoginPage {
    private final SelenideElement usernameInput = $(By.id("user-name"));
    private final SelenideElement passwordInput = $(By.id("password"));
    private final SelenideElement loginButton = $(By.id("login-button"));
    private final SelenideElement errorMessage = $(By.cssSelector("[data-test='error']"));

    public void open(String url) {
        com.codeborne.selenide.Selenide.open(url);
    }

    public void login(String username, String password) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        loginButton.click();
    }

    public void verifyErrorMessage(String expectedText) {
        errorMessage.shouldBe(visible).shouldHave(text(expectedText));
    }

    public boolean isOnLoginPage() {
        return loginButton.is(visible);
    }
}