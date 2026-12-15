# UI Web testing (AQA)

The project demonstrates **two architectural approaches** to building E2E tests for a web application using **Java + Selenide**:

1.  **Cucumber (BDD)** — scenarios in Russian in Gherkin format
2.  **JUnit 5 + Fluent Page Object** — classic tests with a chain of method calls

The application under test is **[SauceDemo](https://www.saucedemo.com/)**.

---
## Project goal

- To refine the **Page Object** pattern in two implementations
- To compare the **BDD approach** (Cucumber) and the **classic approach** (JUnit 5)
- To implement a **Fluent Interface** for readable call chains
- To set up test isolation via `@Before`/`@After` hooks
- To integrate **Allure** for report generation

---
## Technology stack

| Technology | Purpose |
| :--- | :--- |
| **Java 11+** | Test writing language |
| **Selenide** | UI automation framework (wrapper over Selenium) |
| **Cucumber 7** | BDD framework (Gherkin scenarios in Russian) |
| **JUnit 5 (Jupiter)** | Test runner for the NoCucumber part |
| **JUnit Platform Suite** | Running Cucumber scenarios via `@Suite` |
| **Allure** | Generating detailed reports |
| **Page Object Pattern** | Architectural pattern |
| **Fluent Interface** | Call chain pattern (NoCucumber) |
| **Maven** | Dependency management and build |

---

## Project structure

```

├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   │   ├── Cucumber/                    # Page Object for BDD tests
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── LoginPageGenerated.java  # AI-generated version
│   │   │   │   ├── ProductsPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   └── CheckoutPage.java
│   │   │   │
│   │   │   └── NoCucumber/                  # Page Object for JUnit tests (Fluent)
│   │   │       ├── LoginPageNoCucumber.java
│   │   │       ├── ProductsPageNoCucumber.java
│   │   │       ├── CartPageNoCucumber.java
│   │   │       └── CheckoutPageNoCucumber.java
│   │
│   └── test/
│       ├── java/
│       │   ├── tests/                       # Cucumber part
│       │   │   ├── CucumberHooks.java       # @Before / @After hooks
│       │   │   ├── CucumberRunner.java      # @Suite runner
│       │   │   └── SauceDemoSteps.java      # Step definitions (RU)
│       │   │
│       │   └── tests/NoCucumber/            # JUnit part
│       │       ├── BaseTest.java            # Base class with settings
│       │       ├── LoginTest.java           # Authorization tests
│       │       └── CheckoutTest.java        # Order placement tests
│       │
│       └── resources/
│           ├── features/                    # Gherkin files (.feature)
│           └── allure.properties
│
├── pom.xml
├── .gitignore
└── README.md
```
## Requirements

Before running, make sure you have the following installed:

- ✅ **JDK 21** or higher
- ✅ **Gradle 8.x** (or use `./gradlew`)
- ✅ **Google Chrome** (latest stable version)
- ✅ **Git** (for cloning the repository)


```
