package tests.NoCucumber;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {

    @BeforeEach
    public void setUp() {
        // Базовые настройки Selenide
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        Configuration.headless = false;

        // 1. Открываем целевой сайт, чтобы получить правильный домен (origin)
        Selenide.open("https://www.saucedemo.com/");

        // 2. Теперь, когда мы на нужном домене, очистка сработает корректно
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();

        // 3. Перезагружаем страницу, чтобы интерфейс отрисовался с чистой корзиной
        Selenide.refresh();
    }
}