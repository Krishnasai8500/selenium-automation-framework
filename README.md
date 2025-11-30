# 🚀 Selenium Automation Framework (Java + TestNG)

[![MIT License](https://img.shields.io/badge/License-MIT-green.svg)](https://choosealicense.com/licenses/mit/)
![Java](https://img.shields.io/badge/Java-11%2B-red?style=flat&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.x-brightgreen?style=flat&logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-Testing%20Framework-orange?style=flat)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-blue?style=flat&logo=apache-maven)

A lightweight, beginner-friendly Selenium automation framework built using **Java**, **TestNG**, and the **Page Object Model (POM)**. This framework automates Wikipedia search functionality and validates page titles as part of an automated UI test suite.

---

## ✨ Features

### 🧪 Test Automation Capabilities
- 🖥️ **Browser Automation**: Opens Wikipedia using Selenium WebDriver
- 🔍 **Search Functionality**: Performs automated search operations
- ✔️ **Validation**: Verifies article headings and page content
- 📸 **Screenshot Capture**: Automatically captures screenshots on test failure
- 🧩 **Page Object Model**: Clean separation of page objects and test logic
- ⏳ **Explicit Waits**: Ensures stability with proper wait mechanisms
- ⚙️ **Maven Integration**: Executes tests via Maven & TestNG

### 🛠 Technical Highlights
- Java-based UI automation
- Clean POM folder structure
- TestNG suite with annotations
- WebDriverManager for automatic driver setup
- Surefire plugin integration for reporting

---

## 🚀 Getting Started

### 📌 Prerequisites
- Java 11 or higher
- Apache Maven
- Google Chrome browser
- VS Code or IntelliJ IDEA

Check your installations:
```bash
java -version
mvn -v
```

### ⚙️ Installation

1. **Clone the repository**
```bash
git clone https://github.com/Krishnasai8500/selenium-automation-framework.git
cd selenium-automation-framework
```

2. **Run all tests**
```bash
mvn test
```

3. **Run specific test**
```bash
mvn -Dtest=tests.SearchTest test
```

4. **View Reports**
- TestNG report: `test-output/index.html`
- Surefire reports: `target/surefire-reports/`
- Failure screenshots: `/screenshots/`

---

## 💻 Usage

1. Navigate to the project directory
2. Execute tests using Maven commands
3. View test results in the generated reports
4. Check screenshots folder for failure evidence
5. Modify test cases in `src/test/java` as needed

---

## 🧰 Project Structure

```
selenium-automation-framework/
├── pom.xml
├── testng.xml
├── README.md
├── .gitignore
├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   │   ├── HomePage.java
│   │   │   └── SearchResultPage.java
│   │   └── utils/
│   │       └── DriverManager.java
│   └── test/java/
│       ├── BaseTest.java
│       └── SearchTest.java
├── screenshots/
└── test-output/
```

---

## 🧪 How It Works

### ➤ Automation Flow
1. Launch Chrome browser via WebDriver
2. Navigate to https://www.wikipedia.org/
3. Enter search term in search box
4. Submit search form
5. Wait for article page to load
6. Validate heading (id = firstHeading)
7. Close browser session
8. Capture screenshot if test fails

### ➤ Key Concepts Used
- **Page Object Model (POM)**: Separates page elements from test logic
- **Explicit Waits**: Handles dynamic content loading
- **Assertions**: Validates expected outcomes
- **TestNG Lifecycle**: Uses `@BeforeMethod` and `@AfterMethod`
- **Driver Management**: Automatic driver setup with WebDriverManager

---

## 🛠️ Tech Stack

- **Language**: Java
- **Automation Tool**: Selenium WebDriver
- **Testing Framework**: TestNG
- **Build Tool**: Maven
- **Driver Manager**: WebDriverManager

---

## 📡 Test Reference

### Test Cases

| Test Name | Description | Validation |
|-----------|-------------|------------|
| SearchTest | Wikipedia search automation | Verifies article heading |

---

## 🤝 Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgments

- [Selenium WebDriver](https://www.selenium.dev/) for providing the automation framework
- [TestNG](https://testng.org/) for the testing framework
- The Java automation community for excellent documentation
- All contributors who help improve this project

---

<div align="center">

Made with ❤️ by **Krishna Sai**

</div>
