# Playwright with Java

A UI test automation framework built with Playwright, Java and TestNG. It tests the login flow of a practice website.

## Features

- Page Object Model (`LoginPage`)
- Data-driven tests with JSON test data
- Soft assertions and Playwright auto-retrying assertions
- Retry analyzer for flaky tests
- Parallel execution with `ThreadLocal` browser contexts

## Tech stack

Java 17, Playwright, TestNG, Maven, Gson

## How to run

```
git clone https://github.com/sridhartk3/playwright-ai-framework.git
cd playwright-ai-framework
mvn test
```

## Project structure

```
src/main/java/pages     Page Objects
src/test/java/tests     Test classes and BaseTest
src/test/resources      JSON test data
testng.xml              Suite and parallel settings
```

## Results

6 tests ran in about 30 seconds in parallel, compared with about 41 seconds in a single thread.
![Allure report](docs/allure-overview.png)