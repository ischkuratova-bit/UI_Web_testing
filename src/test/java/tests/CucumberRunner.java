package tests;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeClassNamePatterns(".*") // Включает все сценарии в обработку движком
@SelectClasspathResource("features") // Ищет .feature файлы в папке src/test/resources/features
@ConfigurationParameter(
        key = Constants.GLUE_PROPERTY_NAME,
        value = "tests" // Пакет, где лежат ваши Java-классы с кодом шагов (Step Definitions)
)
@ConfigurationParameter(
        key = Constants.PLUGIN_PROPERTY_NAME,
        value = "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm, pretty" // Формирование отчетов Allure
)
public class CucumberRunner {
    // Класс должен оставаться абсолютно пустым.
    // Аннотации выше конфигурируют JUnit Platform Engine для запуска Cucumber.
}
