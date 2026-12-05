@step5
Feature: Shopping Cart and Checkout Full Coverage

  # Covers TC-CT-01 & TC-CT-02 (Empty cart state & hidden Place Order button)
  Scenario: 1. Verify empty shopping cart initial state and disabled Place Order
    Given the user navigates to the Cart page
    Then the shopping cart should be empty
    And the Place Order button should not be displayed

  # Covers TC-CT-03, TC-CT-04 (Header Cart Badge = "1"), & TC-CT-14 (Coupon UI controls)
  Scenario: 2. Verify adding a single product updates header badge and displays coupon controls
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    Then the header cart badge count should be "1"
    When the user navigates to the Cart page
    Then the Cart page should display "Fruit Overlays"
    And the coupon input and Apply button should be displayed

  Scenario: 3. Verify adding multiple quantities of a single product 
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "3" and clicks Add to Cart
    And the user navigates to the Cart page
    Then the Cart page should display "Fruit Overlays"
    And the Cart page should display quantity "3"

  # Covers TC-CT-06 (Adding multiple distinct products to cart)
Scenario: 4. Verify adding multiple distinct products to the shopping cart
  Given the user navigates to the Products page
  When the user filters products by category "Accompaniments"
  And the user opens the product "Fruit Overlays"
  And the user selects quantity "1" and clicks Add to Cart
  And the user navigates to the Products page
  And the user filters products by category "All"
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

  # Covers TC-CT-17, TC-CT-18, TC-CT-19, TC-CT-20, & TC-CT-21 (Invalid, empty, whitespace, lowercase, & SQLi coupons)
  Scenario Outline: 8. Verify coupon validation handles invalid, empty, whitespace, lowercase, and SQLi inputs
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user applies coupon code "<CouponCode>"
    Then the page body should not be empty

    Examples:

      | CouponCode     |
      | INVALIDCODE999 |
      |                |
      |                |
      | signup30       |
      | ' OR 1=1 --    |


  # Covers TC-CT-26 (Authenticated checkout flow with coupon)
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
    
    # Covers TC-CT-08 (Clicking product link in cart navigates to Product Details)
  Scenario: 13. Verify clicking product title inside cart navigates to Product Details
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    When the user clicks the product link "Fruit Overlays" in the cart
    Then the URL should contain "/catalog/product"
    
    # Covers TC-CT-12 & TC-CT-13 (Cart persistence across page refresh and subpage navigation)
  Scenario: 14. Verify cart contents persist across page refresh and subpage navigation
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    And the user refreshes the browser page
    Then the Cart page should display "Fruit Overlays"
    When the user clicks the "Blog" header link
    And the user clicks the "Our story" header link
    And the user navigates to the Cart page
    Then the Cart page should display "Fruit Overlays"
    
    # Covers TC-CT-24 (Guest cart retained after logging in as carlos)
  Scenario: 15. Verify guest cart items are retained after logging in
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Account login page
    And the user logs in with username "carlos" and password "hunter2"
    And the user navigates to the Cart page
    Then the Cart page should display "Fruit Overlays"
