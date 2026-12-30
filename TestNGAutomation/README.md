# Selenium + TestNG Automation Project

## Requirements
- JDK 17 or later
- IntelliJ IDEA
- Google Chrome
- Internet connection (Maven dependencies, ChromeDriver setup and practice site)

Selenium 4 includes Selenium Manager, which can automatically resolve a compatible ChromeDriver. No separate driver download or WebDriverManager dependency is required.

## Run
1. Extract the ZIP.
2. IntelliJ IDEA → Open → select the `TestNGAutomation` folder containing `pom.xml`.
3. Wait for Maven dependency import to finish.
4. Set Project SDK to JDK 17 or later.
5. Run `testng.xml` from IntelliJ, or run `mvn clean test` in the project terminal.

TestNG/Surefire reports: `target/surefire-reports/index.html`

## Practice site and credentials
https://the-internet.herokuapp.com/login
Username: `tomsmith`
Password: `SuperSecretPassword!`

This public demo website needs internet access and may occasionally be unavailable.

## Concepts included
- `@BeforeClass`, `@AfterClass`, `@BeforeMethod`, `@AfterMethod`
- `@Test`, priority, enabled
- groups, dependsOnMethods
- invocationCount, timeOut
- `@Parameters` and `@Optional`
- `@DataProvider(parallel = true)`
- Hard Assert and SoftAssert
- `ITestListener`
- TestNG XML suite configuration
- Parallel execution and Maven Surefire report

## Parallel execution details
- `parallel="tests"` runs the three XML `<test>` sections concurrently.
- `thread-count="3"` allows up to three test-section threads.
- `data-provider-thread-count="3"` allows parallel DataProvider invocations.
- `ThreadLocal<WebDriver>` gives each executing thread an independent browser driver.

`priority` is not a global ordering guarantee across parallel XML test sections. `dependsOnMethods` is used within its test class. Every test method receives a fresh browser because setup runs before each method.

This is a learning/demo framework, not a production-ready framework.
