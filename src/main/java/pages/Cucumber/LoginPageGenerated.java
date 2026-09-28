//Промпт для ИИ:
//"Сгенерируй Java-класс для страницы входа (LoginPage) с использованием шаблона Page Object
// и Selenide. На странице есть поля для ввода имени пользователя (id='user-name') и
// пароля (id='password'), а также кнопка 'Войти' (id='login-button'). Добавь метод для
// успешного входа в систему и метод для проверки сообщения об ошибке."



package pages.Cucumber;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPageGenerated {
    // Локаторы
    private SelenideElement usernameField = $(By.id("user-name"));
    private SelenideElement passwordField = $(By.id("password"));
    private SelenideElement loginButton = $(By.id("login-button"));
    private SelenideElement errorMessage = $(By.cssSelector("h3[data-test='error']"));

    // Метод для открытия страницы
    public void openPage() {
        com.codeborne.selenide.Selenide.open("https://www.saucedemo.com/");
    }

    // Метод для ввода логина
    public void enterUsername(String username) {
        usernameField.setValue(username);
    }

    // Метод для ввода пароля
    public void enterPassword(String password) {
        passwordField.setValue(password);
    }

    // Метод для нажатия кнопки входа
    public void clickLoginButton() {
        loginButton.click();
    }

    // Метод для полного входа
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // Метод для проверки ошибки
    public void verifyErrorMessage(String expectedError) {
        errorMessage.shouldBe(visible);
        errorMessage.shouldHave(text(expectedError));
    }

    // Метод для успешного входа
    public void successfulLogin() {
        login("standard_user", "secret_sauce");
    }
}
