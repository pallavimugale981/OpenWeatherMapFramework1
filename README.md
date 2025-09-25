## OpenWeatherMap Test Automation Framework
# Project Overview

This project demonstrates test automation for the public OpenWeatherMap microservice.
It includes API tests (using RestAssured) and UI tests (using Selenium WebDriver) with TestNG as the test framework, and integrates Allure Reports for detailed test reporting.
## Tech Stack

Java 17+

Maven (dependency management & build tool)

TestNG (test framework)

RestAssured (API testing)

Selenium + WebDriverManager (UI automation)

Allure (reporting)
## Setup Instructions
1. Clone the repository
git clone https://github.com/pallavimugale981/OpenWeatherMapFramework1.git
cd OpenWeatherMapFramework

##2. Install dependencies

Make sure you have Java 17+ and Maven installed, then run:
mvn clean install

## Configure API Key

1.Get a free API key from [OpenWeatherMap API](https://home.openweathermap.org/api_keys).

2.Open the file:src/test/java/com/example/weather/ApiBaseTest.java

3.Replace this line:
protected static final String API_KEY = "YOUR_API_KEY";
with your actual API key.

##▶️ Run Tests
Option 1: Run with Maven
mvn clean test

Option 2: Run via IDE (Eclipse/IntelliJ)

Right-click src/test/resources/testng.xml

Select Run As → TestNG Suite

##📊 Generate Allure Report
Step 1: Run tests (to produce results)
mvn clean test
Step 2: Serve the report
mvn allure:serve

This will generate and open a beautiful HTML report in your browser, showing:

Test results (passed, failed, skipped)

API and UI test breakdown

Step descriptions

##✅ Test Coverage
🔹 API Tests

1.Happy Path

a.Valid city lookup (London)

b.Valid coordinates lookup (lat=35.0, lon=139.0)

2.Unhappy Path

a.Invalid city name → Expect 404 city not found

b.Invalid API key → Expect 401 Unauthorized

##🔹 UI Tests

OpenWeatherMap homepage loads

Page title contains “OpenWeather”

##Project Structure
OpenWeatherMapFramework/
│── pom.xml
│── README.md
│── src/
│   ├── main/
│   └── test/
│       ├── java/com/example/weather/
│       │   ├── ApiBaseTest.java
│       │   ├── UiBaseTest.java
│       │   ├── WeatherApiUtils.java
│       │   ├── HappyPathApiTests.java
│       │   ├── UnHappyPathApiTests.java
│       │   └── UiSmokeTests.java
│       └── resources/
│           └── testng.xml
│── target/
    └── allure-results/   (generated after tests)

## How It Meets Requirements

✅ Automated tests for a public microservice → OpenWeatherMap API

✅ Happy Path scenarios → valid city & coordinates

✅ Unhappy Path scenarios → invalid city, invalid API key

✅ Common functionalities → separated ApiBaseTest, UiBaseTest, and WeatherApiUtils

✅ Clear instructions → this README covers setup, API key config, running, and reporting

✅ Reporting mechanism → Allure integrated with Maven (mvn allure:serve)

###Author:
Pallavi Mugale



