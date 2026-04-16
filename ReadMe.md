# ParaBank Web Automation Framework

This project provides a technical implementation of an automated testing suite for the ParaBank registration module. The architecture utilizes the Page Object Model (POM) to ensure a clean separation between UI locators and test execution logic.

## Technical Stack
* **Language:** Java
* **Automation:** Selenium WebDriver
* **Test Engine:** TestNG
* **Build Tool:** Maven
* **Design Pattern:** Page Object Model (POM)

## Project Structure
The repository is organized into distinct layers to follow maintainable automation practices:
* **src/main/java/pages:** Contains the `RegisterPage` class, defining WebElements via `@FindBy` and `PageFactory`.
* **src/test/java/tests:** Contains the `RegisterTests` class, managing the test lifecycle, assertions, and synchronization.

## Test Scenarios and Observations
The suite validates critical functional requirements, including positive registration paths and boundary validation checks.

| Case ID | Technical Description | Execution Status |
|---------|-----------------------|------------------|
| **TC_REG_001** | Successful account creation with unique dynamic data | Passed |
| **TC_REG_002** | Validation of duplicate username constraints | Failed (Defect) |
| **TC_REG_003** | Mandatory field validation during form submission | Passed |
| **TC_REG_007** | Boundary analysis of name fields with special characters | Passed/Failed |

## QA Insights: Defect Documentation
During the execution of **TC_REG_002**, a functional defect was identified. The application failed to enforce username uniqueness and did not provide the expected validation message, often resulting in an unhandled internal server error. This behavior has been documented for further regression analysis.

## Data Management and Security
* **Anonymized Inputs:** All test data is fully anonymized and contains no real-world personal identifiers.
* **Dynamic Generation:** Usernames and identifiers are generated using system-level timestamps to prevent data collisions and ensure independent execution.
* **Stability:** Explicit and implicit wait strategies are integrated to handle server-side latency and ensure reliable test results.

## Setup and Execution
1. Clone the repository.
2. Verify Maven configuration.
3. Run the following command in the project root:
   ```bash
   mvn test