# SauceDemo UI Automation Project

A Selenium-based UI automation framework developed to validate the core e-commerce workflows of the SauceDemo (Swag Labs) application. The project automates major user journeys including authentication, product operations, cart functionality, sorting, and checkout processes using Java and Selenium WebDriver.

---

## Automated Test Flows

### LoginFlow

Validates successful login using valid credentials.

### InvalidLoginFlow

Verifies error handling for invalid login attempts.

### LogoutFlow

Ensures users can securely logout from the application.

### SortAZFlow

Verifies products can be sorted alphabetically (A → Z).

### PriceSortFlow

Validates sorting products by price.

### ProductDetailsFlow

Opens and validates individual product detail pages.

### AddProductFlow

Adds a single product to the cart.

### RemoveProductFlow

Removes products from the cart.

### MultipleProductFlow

Adds multiple products simultaneously.

### CheckoutFlow

Automates complete end-to-end checkout process.

---

## Tech Stack

| Technology         | Usage                 |
| ------------------ | --------------------- |
| Java               | Programming Language  |
| Selenium WebDriver | UI Automation         |
| Maven              | Dependency Management |
| IntelliJ IDEA      | IDE                   |
| ChromeDriver       | Browser Automation    |
| TestNG             | Test Execution        |

---

##  Project Structure

```text
src
└── test
    └── java
        ├── AddProductFlow.java
        ├── CheckoutFlow.java
        ├── InvalidLoginFlow.java
        ├── LoginFlow.java
        ├── LogoutFlow.java
        ├── MultipleProductFlow.java
        ├── PriceSortFlow.java
        ├── ProductDetailsFlow.java
        ├── RemoveProductFlow.java
        └── SortAZFlow.java
```

---

## Setup & Execution

### Prerequisites

* JDK 11+
* Maven
* Google Chrome Browser
* Selenium Dependencies

### Run Tests

1. Clone the repository.
2. Open project in IntelliJ IDEA.
3. Load Maven dependencies from `pom.xml`.
4. Run any automation flow individually.

Example:

```text
Right Click → LoginFlow.java → Run
```

---

## Key Highlights

* End-to-End UI Automation
* Functional Testing Coverage
* Cross Browser Validation
* Responsive UI Validation
* Modular Selenium Scripts
* Real-world E-commerce Flow Automation
* Reusable and Scalable Test Design
