# Cucumber Login Tests

Automated browser tests for the login page of the Ndosi Test Automation practice site. The project uses Cucumber with Gherkin scenario examples, TestNG, Selenium WebDriver, and Maven.

## Requirements

- Java 21
- Maven
- Google Chrome

## Run the tests

From the project directory, run:

```powershell
mvn test
```

Chrome opens while the scenarios run. Successful-login pages and failed-login alerts remain visible briefly before the browser continues.

## Scenarios

The feature file, `src/test/resources/Feautures/login.feature`, contains:

- Five successful-login examples using email and password values from the Examples table.
- Two failed-login examples that check the displayed validation messages.

The TestNG runner is `src/test/java/TestRunner.java`.

## Project structure

```text
src/
├── test/
│   ├── java/
│   │   ├── TestRunner.java
│   │   └── loginSteps.java
│   └── resources/
│       └── Feautures/
│           └── login.feature
└── main/
    └── java/
        └── org/example/Main.java
```

## Notes

- The tests require an internet connection to reach the practice site.
- Login example data is maintained in the feature file.
- Selenium Manager handles ChromeDriver setup when needed.
