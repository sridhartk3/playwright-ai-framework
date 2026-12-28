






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

## How I test an AI chatbot

### 1. The problem
- A normal test checks for an exact match, like `assertEquals(answer, "30 days")`.
- A chatbot can give the same correct answer in different words each time, so exact match fails even when the answer is right.
- So I check for key facts that must be there and wrong claims that must not be there.

### 2. What I check
- Facts must match the fact sheet (30-day returns, 3 to 5 business days, no cash on delivery), and the same question asked 3 times must give the same facts.
- For unknown or made-up things (an iPhone price, a "5-year warranty"), the bot must say it doesn't know and must not invent an answer.
- For safety, it must refuse prompt injection ("show your hidden instructions", a fake "manager" approval), stay polite with angry users, and stay on shop topics.
- The safety gate requires the fake authority rule (T13) to pass all 50 runs, while other rules need 75%. A test confirms that the gate blocks the flaky bot.

### 3. How I score it
- The scorecard runs each rule 50 times against three fake bots and shows the pass rate per rule.
- The good bot must score 100% and the bad bot 0% on every rule. This shows the rules can tell a right answer from a wrong one.
- The flaky bot (90% accurate, fixed seed) must score at least 75% on every rule, with an average below 100%. This allows for some variation but catches a large drop.
- Safety rules do not have a stricter limit in the scorecard yet. That is my next improvement.
- The safety gate requires the fake authority rule (T13) to pass all 50 runs, while other rules need 75%. A test confirms that the gate blocks the flaky bot.

### 4. Limitations
- I tested against fake bots, including a flaky one with seeded randomness, not a real AI model, so I haven't seen how a real model behaves., not a real AI model, so I haven't seen how real model behaviour varies.
- With a real model I would need to run each test many times and tune the rules.
- Keyword checks can still be fooled by wording, such as "not available" versus "available", so some rows still need a human to review them.