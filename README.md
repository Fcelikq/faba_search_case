# Trendyol Web Automation

## Overview
This automation framework is built using **Selenium WebDriver**, **Java 21**, and **TestNG** to enable efficient and maintainable automated UI testing. It uses the **Page Object Model (POM)** pattern to separate test logic from UI details, facilitating easier maintenance and scalability. Tests are designed to run in parallel to speed up execution.

## Tech Stack
- Java 21
- Selenium WebDriver
- TestNG
- Maven
- ExtentReports (for test reporting)

## Prerequisites
- Java Development Kit (JDK) 21
- Maven 3.6+
- Chrome and/or Firefox browsers installed
- IDE (e.g., IntelliJ IDEA, Eclipse)

## Setup
1. Clone the repository: git clone [repository-url]
2. Install dependencies: mvn clean install
3. Run test via maven which will run default on Chrome browser: mvn clean test
4. Optionally, the browser can be specified as a parameter. Chrome and Firefox are supported.

## Key Features

### Page Object Model (POM)
- Each web page is modeled as a dedicated Page Object class
- Clear separation of test logic and UI elements
- Enhances code readability and maintainability

### Comprehensive Reporting
- Integrated ExtentReports for detailed and interactive HTML reports
- Captures screenshots on test failure for faster debugging  