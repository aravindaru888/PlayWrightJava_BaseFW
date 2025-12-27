```markdown
# Playwright Java Framework (Maven + TestNG + Allure)

This repository is a starter enterprise-ready framework using:
- Playwright Java
- TestNG
- Allure reporting
- Data driven using CSV / JSON
- Page Object Model (POM)
- Thread-safe Playwright factory for parallel execution
- API onboarding ready via RestAssured

Prerequisites
- Java 17+
- Maven 3.8+
- (optional) Allure CLI for `allure serve` / `allure open`

Setup
1. Install Playwright browsers (the maven plugin also does this):
   mvn com.microsoft.playwright:playwright-maven-plugin:${playwright.version}:install

2. Run tests:
   mvn clean test

3. Generate / serve Allure report:
   - If you have allure commandline installed:
     mvn clean test
     allure serve target/allure-results
   - Or use maven-allure plugin (see plugin docs).

Configuration
- src/test/resources/config.properties contains environment settings (base URL, headless, browser, etc).
- Data files in src/test/resources/testdata (CSV / JSON).

Adding tests
- Use Page Objects under com.example.framework.pages
- Use data providers in com.example.framework.dataproviders
- For API tests extend com.example.framework.api.ApiTestBase

Notes
- Listener will attach screenshots to Allure on test failure.
- PlaywrightFactory uses ThreadLocal storage so tests can run in parallel safely.
```