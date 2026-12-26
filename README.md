






![tests](https://github.com/sridhartk3/playwright-ai-framework/actions/workflows/tests.yml/badge.svg)

# Playwright with Java

A test automation framework built with Playwright, RestAssured, Java and TestNG. It covers UI, API, authentication and hybrid API+UI flows against practice sites.

## Features

- Page Object Model (`LoginPage`)
- Data-driven tests with JSON test data
- Soft assertions and Playwright auto-retrying assertions
- Retry analyzer for flaky tests
- Parallel execution with `ThreadLocal` browser contexts
- API tests with RestAssured: GET, POST, auth, request specs, JSON schema validation
- Hybrid tests: log in through the API, then verify in the browser
- Allure reporting



## Tech stack

Java 17, Playwright, RestAssured, TestNG, Maven, Gson, Allure.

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

18 tests ran in about 30 seconds in parallel, compared with about 41 seconds in a single thread.
![Allure report](docs/allure-overview.png)

## Demo
https://github.com/user-attachments/assets/de88a7a2-f714-4456-9aba-72bf678649e0

## Chatbot scorecard
The tests score the chatbot's answers and write the result to [docs/scorecard.md](docs/scorecard.md).