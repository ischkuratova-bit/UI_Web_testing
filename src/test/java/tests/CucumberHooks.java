package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CucumberHooks {

    @Before
    public void setUp() {
        // Базовые настройки браузера с безопасными дефолтными значениями
        Configuration.browser = System.getProperty("browser", "chrome");
        Configuration.browserSize = System.getProperty("resolution", "1920x1080");
        Configuration.headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        // ЗАЩИТА ОТ КРАША: Проверяем, что пришло число, а не строка "property(java.time.Duration...)"
        String timeoutProp = System.getProperty("timeout");
        long timeoutValue = 10000; // Стандартный таймаут Selenide (10 секунд)

        try {
            if (timeoutProp != null && !timeoutProp.contains("property") && !timeoutProp.equals("undefined")) {
                timeoutValue = Long.parseLong(timeoutProp.trim());
            }
        } catch (NumberFormatException e) {
            // Если пришел невалидный текст, плавно откатываемся на дефолтные 10000 мс
        }
        Configuration.timeout = timeoutValue;

        // Открываем главную страницу тестируемого сайта
        Selenide.open(System.getProperty("testUrl", "https://saucedemo.com"));

        // Полная очистка состояния сессии на нужном домене
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();
    }

    @After
    public void tearDown() {
        // Закрываем браузер после каждого сценария Cucumber, чтобы изолировать тесты
        Selenide.closeWebDriver();
    }
}