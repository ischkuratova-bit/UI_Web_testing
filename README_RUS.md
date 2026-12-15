# UI Web testing (AQA)

Проект демонстрирует **два архитектурных подхода** к построению E2E-тестов веб-приложения на **Java + Selenide**:

1.  **Cucumber (BDD)** — сценарии на русском языке в формате Gherkin
2.  **JUnit 5 + Fluent Page Object** — классические тесты с цепочкой вызовов методов

В качестве тестируемого приложения используется **[SauceDemo](https://www.saucedemo.com/)**.

---
##  Цель проекта

- Отработать паттерн **Page Object** в двух реализациях
- Сравнить **BDD-подход** (Cucumber) и **классический подход** (JUnit 5)
- Реализовать **Fluent Interface** для читаемых цепочек вызовов
- Настроить изоляцию тестов через хуки `@Before`/`@After`
- Интегрировать **Allure** для генерации отчётов

---
##  Стек технологий

| Технология | Назначение |
| :--- | :--- |
| **Java 11+** | Язык написания тестов |
| **Selenide** | Фреймворк для UI-автоматизации (обёртка над Selenium) |
| **Cucumber 7** | BDD-фреймворк (Gherkin-сценарии на русском) |
| **JUnit 5 (Jupiter)** | Тестовый раннер для NoCucumber-части |
| **JUnit Platform Suite** | Запуск Cucumber-сценариев через `@Suite` |
| **Allure** | Генерация детализированных отчётов |
| **Page Object Pattern** | Архитектурный паттерн |
| **Fluent Interface** | Паттерн цепочки вызовов (NoCucumber) |
| **Maven** | Управление зависимостями и сборка |

---

##  Структура проекта

```

├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   │   ├── Cucumber/                    # Page Object для BDD-тестов
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── LoginPageGenerated.java  # AI-сгенерированная версия
│   │   │   │   ├── ProductsPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   └── CheckoutPage.java
│   │   │   │
│   │   │   └── NoCucumber/                  # Page Object для JUnit-тестов (Fluent)
│   │   │       ├── LoginPageNoCucumber.java
│   │   │       ├── ProductsPageNoCucumber.java
│   │   │       ├── CartPageNoCucumber.java
│   │   │       └── CheckoutPageNoCucumber.java
│   │
│   └── test/
│       ├── java/
│       │   ├── tests/                       # Cucumber-часть
│       │   │   ├── CucumberHooks.java       # @Before / @After хуки
│       │   │   ├── CucumberRunner.java      # @Suite раннер
│       │   │   └── SauceDemoSteps.java      # Step definitions (RU)
│       │   │
│       │   └── tests/NoCucumber/            # JUnit-часть
│       │       ├── BaseTest.java            # Базовый класс с настройками
│       │       ├── LoginTest.java           # Тесты авторизации
│       │       └── CheckoutTest.java        # Тесты оформления заказа
│       │
│       └── resources/
│           ├── features/                    # Gherkin-файлы (.feature)
│           └── allure.properties
│
├── pom.xml
├── .gitignore
└── README.md
```
##  Требования

Перед запуском убедитесь, что у вас установлены:

- ✅ **JDK 21** или выше
- ✅ **Gradle 8.x** (или используйте `./gradlew`)
- ✅ **Google Chrome** (последняя стабильная версия)
- ✅ **Git** (для клонирования репозитория)


```bash
