# QA Automation Testing Framework

A QA Automation Testing Framework designed to test the e-commerce workflow of [SauceDemo](https://www.saucedemo.com). 
It is built using Java, Selenium WebDriver, TestNG, and Maven, following the Page Object Model (POM) design pattern.

## Tools and Technologies Used
- **Java 11**: Programming language.
- **Selenium WebDriver (4.18.1)**: Web browser automation tool.
- **TestNG (7.9.0)**: Testing framework for structured test execution and reporting.
- **Maven**: Dependency management and build tool.
- **WebDriverManager**: Automated setup and management of browser drivers (ChromeDriver).
- **Design Pattern**: Page Object Model (POM).

## Project Structure
- `src/main/java/pages`: Contains all the Page Object classes with their respective locators and action methods.
- `src/main/java/utils/DriverSetup.java`: Handles WebDriver initialization and common wait-enabled click/send keys methods.
- `src/test/java/tests`: Contains the TestNG classes detailing the automated scenarios.
- `testng.xml`: The main suite file to orchestrate test execution in batch mode.
- `pom.xml`: Keeps track of Maven dependencies and plugins.

## Prerequisites
- **Java JDK 11** or higher.
- **Apache Maven** installed and configured on your path.
- **Git** (optional, for version control).
- IDE (IntelliJ IDEA, Eclipse, or VS Code with Java Extension Pack).

## How to Run the Tests

### From IDE (VS Code / IntelliJ)
1. Open the project in your IDE.
2. Ensure Maven dependencies are downloaded.
3. Open `testng.xml`, right-click on the editor, and select **Run** -> **TestNG Suite** (plugin required depending on IDE).
4. Alternatively, you can run individual classes like `LoginTest.java` directly via the IDE test runner.

### Using Maven (Command Line)
1. Open up a terminal in the root of the project (where `pom.xml` belongs).
2. Run the tests by executing the following command:
   ```bash
   mvn clean test
   ```
3. TestNG will execute the tests defined in `testng.xml` via the Maven Surefire plugin.

## Viewing The Report
Once the execution completes (either from the IDE or Maven), TestNG generates an HTML report automatically:
- Navigate to the `target/surefire-reports` folder generated in the project directory.
- Open `emailable-report.html` or `index.html` in your browser to view the detailed test results.
