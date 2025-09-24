<p align="center">
<img width="350" alt="y" src="https://user-images.githubusercontent.com/62071683/85179170-93982080-b280-11ea-8033-9afe7238c044.jpg">
</p>

# Multi-User Login Tests

This project automates the login process for multiple users in a loop using Selenium, Cucumber, and Page Object Model (POM).
It is designed to validate the authentication process at scale by testing bulk user credentials instead of a single login scenario.

# Features

Automated login execution for multiple users in sequence

Data-driven approach (users loaded from external file: Excel/CSV)

Clear separation of concerns with Page Object Model (POM)

Detailed reporting of passed/failed logins

Easy to extend with new user datasets

# Tech Stack

Java

Selenium WebDriver

Cucumber (BDD)

Maven

# Usage

Clone the repository

Add your user credentials file (e.g., users.csv)

Run the test suite with Maven

Reports and results will be generated under the target/ folder.