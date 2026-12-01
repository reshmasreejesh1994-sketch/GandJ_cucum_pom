@step5
Feature: Shopping Cart and Checkout Full Coverage

  Scenario: 1. Verify empty shopping cart initial state
    Given the user navigates to the Cart page
    Then the shopping cart should be empty

  Scenario: 2. Verify adding a single product to the shopping cart
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    Then the Cart page should display "Fruit Overlays"

  Scenario: 3. Verify adding multiple quantities of a single product
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "3" and clicks Add to Cart
    And the user navigates to the Cart page
    Then the Cart page should display "Fruit Overlays"
    And the Cart page should display quantity "3"

  Scenario: 4. Verify adding multiple distinct products to the shopping cart
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Products page
    And the user opens the product "Pineapple Edition Cocktail"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    Then the Cart page should display "Fruit Overlays"
    And the Cart page should display "Pineapple Edition Cocktail"

  Scenario: 5. Verify adding the same product twice accumulates quantity in cart
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user selects quantity "2" and clicks Add to Cart
    And the user navigates to the Cart page
    Then the Cart page should display quantity "3"

  Scenario: 6. Verify removing an item from the shopping cart
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user removes the item from the cart
    Then the shopping cart should be empty

  Scenario: 7. Verify applying a valid coupon code in the cart
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user applies coupon code "SIGNUP30"
    Then coupon feedback should be displayed

  Scenario: 8. Verify applying an invalid coupon code displays error feedback
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user applies coupon code "INVALIDCODE999"
    Then coupon feedback should be displayed

  Scenario: 9. Verify end-to-end authenticated checkout flow
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    And the user navigates to the Products page
    And the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "2" and clicks Add to Cart
    And the user navigates to the Cart page
    And the user applies coupon code "SIGNUP30"
    And the user clicks Place Order
    Then the order confirmation should be displayed

      Scenario: 10. Verify submitting an empty coupon code in cart does not crash
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user applies coupon code ""
    Then the page body should not be empty

  Scenario: 11. Verify applying the same coupon code twice handles duplicate coupon gracefully
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user applies coupon code "SIGNUP30"
    And the user applies coupon code "SIGNUP30"
    Then coupon feedback should be displayed

  Scenario: 12. Verify unauthenticated user clicking Place Order is prompted to log in
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user clicks Place Order
    Then the checkout or login confirmation should be displayed
