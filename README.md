Selenium + Java Mini Project

This repository contains a Selenium automation mini project developed in Java, following the requirements defined in Selenium_MiniProject_Java_2025 Polis.pdf. The project demonstrates best practices in UI and functional test automation using the Page Object Model (POM).

1. Project Overview

This project is a Selenium automation mini project implemented using Java, based on the requirements defined in Selenium_MiniProject_Java_2025 Polis.pdf. The goal of the project is to automate core functional and UI test scenarios for the Tealium demo e-commerce website.

Application Under Test (AUT):https://ecommerce.tealiumdemo.com/

The framework follows industry best practices such as Page Object Model (POM), proper assertions, explicit waits, and test structuring using JUnit/TestNG.

2. Project Objectives

Automate end-to-end user scenarios for an e-commerce platform

Validate UI behavior (hover styles, filters, sorting)

Verify pricing logic and shopping cart functionality

Apply maintainable automation design patterns

Produce a reusable and scalable Selenium framework

3. Technology Stack

Programming Language: Java

Automation Tool: Selenium WebDriver

Test Framework: JUnit or TestNG

Build Tool: Maven

Design Pattern: Page Object Model (POM)

Reporting: Optional (Extent Reports / Surefire Reports)

Version Control: Git

4. Project Structure (POM)

project-root
│── pom.xml
│── src
│   ├── main
│   │   └── java
│   │       ├── pages        # Page Object classes
│   │       └── utils        # Driver, waits, helpers
│   └── test
│       └── java
│           ├── tests        # Test classes
│           └── base         # Base test setup
│── screenshots              # Failure screenshots
│── reports                  # Test reports (optional)

5. Framework Features

Centralized WebDriver management

Explicit waits (WebDriverWait)

Assertions for UI and functional validation

Screenshot capture on test failure

Reusable page methods

Maven-based dependency management

6. Test Scenarios Implemented

Test 1: Create an Account

Steps:

Navigate to the application

Open Account → Register

Verify page title

Fill registration form

Submit registration

Verify success message

Log out

Expected Result: Account is created successfully and confirmation message is displayed.

Test 2: Sign In

Steps:

Navigate to application

Open Account → Sign In

Login with registered credentials

Verify username is displayed

Log out

Expected Result: User is logged in successfully.

Test 3: Hover Style Verification

Precondition: User is logged in

Steps:

Hover over Woman → View All Woman

Hover over a product

Verify CSS style changes

Expected Result: Hover styles are applied correctly.

Test 4: Sale Products Style Check

Precondition: User is logged in

Steps:

Navigate to Sale → View All Sale

Verify original and discounted prices

Check original price color (grey + strikethrough)

Check discounted price color (blue, no strikethrough)

Expected Result: Sale price styling is correct.

Test 5: Page Filters Validation

Precondition: User is logged in

Steps:

Navigate to Man → View All Men

Filter by black color

Verify blue border on selected color

Filter by price ($0.00 - $99.99)

Verify exactly 3 products are shown

Validate product prices

Expected Result: Filters work correctly and return valid results.

Test 6: Sorting and Wishlist

Precondition: User is logged in

Steps:

Navigate to Woman → View All Woman

Sort products by price

Verify sorting order

Add first two products to wishlist

Verify wishlist count

Expected Result: Products are sorted correctly and wishlist count is accurate.

Test 7: Shopping Cart Test

Precondition: Test 6 completed

Steps:

Open wishlist

Add items to cart (select size and color)

Change quantity of one product

Verify total price calculation

Expected Result: Cart totals are calculated correctly.

Test 8: Empty Shopping Cart

Precondition: Test 7 completed

Steps:

Remove items one by one from cart

Verify cart item count decreases

Confirm empty cart message

Expected Result: Shopping cart is empty and correct message is displayed.

7. Screenshot and Error Handling

Screenshots are captured automatically on test failure

Stored in the /screenshots directory

Helps with debugging failed scenarios

8. How to Run the Tests

Clone the Git repository

Open the project in IntelliJ IDEA / Eclipse

Run mvn clean test

Review results in console or reports

9. Code Changes and Enhancements Added

This section explains the key code changes and additions implemented in the project compared to a basic Selenium setup. These changes were made to meet the project requirements and improve stability, readability, and maintainability.

9.1 Page Object Model (POM) Implementation

What was added:

Separate Java classes for each page (e.g. HomePage, LoginPage, RegisterPage, ProductPage, CartPage)

Web elements defined using @FindBy

Page-specific actions moved into page classes

Why:

Keeps test logic clean and readable

Reduces duplication of locators

Makes maintenance easier when UI changes

Impact:

Test classes now only call page methods instead of directly interacting with WebDriver

9.2 Base Test Class (Driver Management)

What was added:

A BaseTest class to initialize and quit WebDriver

Browser setup handled using @BeforeEach / @BeforeMethod

Cleanup using @AfterEach / @AfterMethod

Why:

Centralizes WebDriver configuration

Prevents duplicated setup code in tests

9.3 Explicit Waits Instead of Thread.sleep

What was changed:

Removed Thread.sleep() usage

Added WebDriverWait with ExpectedConditions

Why:

Improves test reliability

Reduces unnecessary waiting time

Prevents flaky tests

Example Use Cases:

Waiting for elements to be clickable

Waiting for success messages

Waiting for product lists to load

9.4 Assertions for Validation

What was added:

Assertions for titles, messages, prices, styles, and counts

CSS property validation using getCssValue()

Why:

Ensures tests validate expected behavior

Makes failures meaningful and easy to debug

9.5 Screenshot Capture on Test Failure

What was added:

Automatic screenshot capture using TakesScreenshot

Triggered inside test listeners or @AfterMethod

Screenshots saved to /screenshots directory

Why:

Helps debug UI failures

Provides visual evidence for reports

9.6 Hover Actions Using Actions Class

What was added:

Selenium Actions class for hover interactions

Why:

Required for menu navigation (Woman, Man, Sale)

Enables validation of hover-based UI changes

9.7 Style Validation (CSS Checks)

What was added:

CSS checks for color, text-decoration, and borders

Validation of hover effects and sale pricing styles

Why:

Meets UI-focused test requirements

Validates real user-visible behavior, not just classes

9.8 Sorting and Price Validation Logic

What was added:

Logic to extract product prices

Conversion from String to numeric values

Comparison logic to verify sorting order

Why:

Ensures functional correctness of sorting

Prevents false positives

9.9 Reusable Utility Classes

What was added:

Utility classes for waits, actions, and common helpers

Why:

Reduces repeated code

Improves readability and reuse

10. Conclusion

This mini project demonstrates a complete Selenium automation framework using Java and best practices. It covers functional, UI, and validation testing for a real-world e-commerce application and is easily extendable for future enhancements.
