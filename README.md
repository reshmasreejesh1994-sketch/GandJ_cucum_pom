# Gin & Juice Shop — Hybrid Manual & BDD Test Automation Framework

An end-to-end Quality Assurance and BDD test automation suite for Gin & Juice Shop (https://ginandjuice.shop), an e-commerce web application. This project combines structured manual test management, requirements traceability, defect tracking, and automated regression testing across core storefront workflows.

Author: Reshma PS
Repository: [reshmasreejesh1994-sketch/GandJ_cucum_pom](https://github.com)
Application Under Test (AUT): https://ginandjuice.shop


#Tech Stack & Design Architecture

| Component    | Technology / Pattern |
| Programming Language   | Java                          |
| UI Browser Automation    | Selenium WebDriver |
| BDD Framework    | Cucumber (Gherkin `.feature` files + Java Step Definitions) |
| Test Runner & Assertions   | JUnit |
| Build & Dependency Tool | Apache Maven (`pom.xml`) |
| Design Pattern      | Page Object Model (POM) with a centralized `BasePage` wrapper |


#Project Structure


GandJ_cucum_pom/
├── src/
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BasePage.java             # Reusable explicit waits, clicks, inputs, and scroll helpers
│       │   ├── hooks/
│       │   │   └── Hooks.java                # WebDriver initialization, teardown, and failure screenshots
│       │   ├── pages/
│       │   │   ├── CommonPage.java           # Persistent header, cart badge, footer, and newsletter
│       │   │   ├── HomePage.java             # Hero banner, featured products, blog previews, promo banner
│       │   │   ├── ProductsPage.java         # Product catalog grid, category filters, and keyword search
│       │   │   ├── ProductDetailsPage.java   # Store stock availability checks, quantity, and Add to Cart
│       │   │   ├── BlogPage.java             # Blog listing, keyword search, article details, and Our Story
│       │   │   ├── AccountPage.java          # Two-step login, session checks, order history, and logout
│       │   │   └── CartCheckoutPage.java     # Cart item management, coupon redemption, and checkout
│       │   ├── runners/
│       │   │   └── TestRunner.java           # JUnit Cucumber runner configuration
│       │   └── stepDefinitions/          # Glue classes mapping Gherkin steps to Page Objects
│       └── resources/
│           └── features/                     # Modular Cucumber feature files (@step1 – @step5)
└── pom.xml                                   # Maven dependencies and build configuration



#Functional Modules Covered

| Module | Cucumber Tag | Scope Description |

| Module 1: Home & Common Navigation | `@step1` | Home page layout, header/footer links, brand logo navigation, newsletter subscription, and browser history |
| Module 2: Products Catalog & Details | `@step2` | Product catalog grid, category filtering, keyword search, product attributes, live store stock checks, and quantity selection |
| Module 3: Blog & Our Story | `@step3` | Blog post listing, keyword search, article details, back navigation, and brand story narrative |
| Module 4: Account & Authentication | `@step4` | Two-step user login, credential validation, unauthenticated access control, session persistence, order history, and logout |
| Module 5: Shopping Cart & Checkout | `@step5` | Empty cart state, adding/removing items, quantity accumulation, coupon redemption, guest login redirect, and checkout |



#How to Clone & Run Tests

1. Prerequisites
* **Java JDK** installed and configured in system `PATH`
* **Apache Maven** installed
* **Google Chrome** browser installed

2. Clone the Repository
```bash
git clone https://github.com
cd GandJ_cucum_pom
```

3. Run the Full Regression Suite
```bash
mvn clean test
```

4. Run a Specific Module by Cucumber Tag
```bash
mvn test -Dcucumber.filter.tags="@step1"
mvn test -Dcucumber.filter.tags="@step2"
mvn test -Dcucumber.filter.tags="@step3"
mvn test -Dcucumber.filter.tags="@step4"
mvn test -Dcucumber.filter.tags="@step5"
```


