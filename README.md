# ✈️RestAssured API Automation

## Overview

This project contains a comprehensive suite of automated API tests for the Flight Booking API, developed using RestAssured and Java. The purpose of this repository is to validate the functionality, reliability, and performance of the Flight Booking API endpoints as part of Sprint 4 deliverables. It covers test scenarios including authentication, booking, cancellation, user management, and more.

---

## Table of Contents

- [Project Structure](#project-structure)
- [Technology Stack](#technology-stack)
- [Setup & Installation](#setup--installation)
- [Execution Guide](#execution-guide)
- [Test Coverage](#test-coverage)
- [Reporting](#reporting)
- [Best Practices](#best-practices)
- [Contributing](#contributing)
- [License](#license)
- [Contact](#contact)

---

## Project Structure

```
RestAssured_APIAutomation_Sprint4/
├── src/
│   ├── main/
│   └── test/
│       ├── java/
│       │   └── [Test Classes]
│       └── resources/
├── pom.xml
├── README.md
└── [other configuration files]
```

- **src/test/java/**: Contains all test scripts organized by API modules.
- **src/test/resources/**: Includes test data, environment configs, and reporting templates.
- **pom.xml**: Maven build file managing dependencies.
- **README.md**: Project documentation.

---

## Technology Stack

- **Language**: Java
- **API Testing Framework**: RestAssured
- **Build Tool**: Maven
- **Test Runner**: TestNG / JUnit (specify as per your implementation)
- **Reporting**: Extent Reports / Allure (specify as per your implementation)
- **CI/CD Integration**: Jenkins / GitHub Actions (optional)

---

## Setup & Installation

1. **Clone the Repository**
   ```bash
   git clone https://github.com/Saha-Souvik/Flight_Booking_API_Testing.git
   ```
2. **Navigate to the Project Folder**
   ```bash
   cd Flight_Booking_API_Testing/RestAssured_APIAutomation_Sprint4
   ```
3. **Install Dependencies**
   ```bash
   mvn clean install
   ```

---

## Execution Guide

- **Run All Tests**
  ```bash
  mvn test
  ```

- **Run Specific Test Class**
  ```bash
  mvn -Dtest=ClassName test
  ```

- **Configure Test Environment**
  - Update environment variables and endpoint URLs in `src/test/resources/config.properties`.

---

## Test Coverage

- **Authentication APIs**
- **Booking Management**
- **User Profile APIs**
- **Flight Search & Details**
- **Cancellation & Refunds**
- **Negative & Edge Cases**
- **Performance & Reliability**

---

## Reporting

- Test execution reports are generated in the `/target/` directory.
- For advanced reporting, integrate with tools like Allure or Extent Reports.

---

## Best Practices

- All tests follow AAA (Arrange-Act-Assert) structure.
- Data-driven testing is implemented for robust coverage.
- Clear assertions, meaningful logs, and error handling are used.
- Modular and reusable codebase for scalability.

---

## Contributing

Contributions are welcome! Please fork the repository and create a pull request for any enhancements, bug fixes, or new features.

- Follow the existing code style and structure.
- Write clear commit messages.
- Add relevant test cases for new features.

---

## License

Distributed under the MIT License. See [LICENSE](../LICENSE) for details.

---

## Contact

**Maintainer**: [Saha-Souvik](https://github.com/Saha-Souvik)  
**Repository**: [Flight_Booking_API_Testing](https://github.com/Saha-Souvik/Flight_Booking_API_Testing)

For any queries or support, please open an issue or reach out via GitHub.

---
