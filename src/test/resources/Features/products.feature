@step2
Feature: Products Catalog and Product Details Full Coverage

  Scenario: 1. Verify Products catalog loads with complete product cards
    Given the user navigates to the Products page
    Then the catalog should display product cards with titles and prices

  Scenario Outline: 2. Verify filtering products by every category
    Given the user navigates to the Products page
    When the user filters products by category "<Category>"
    Then the URL should contain "<ExpectedParam>"
    And matching products should be displayed in the catalog

    Examples:

      | Category       | ExpectedParam           |
      | All            | /catalog                |
      | Accessories    | category=Accessories    |
      | Accompaniments | category=Accompaniments |
      | Books          | category=Books          |
      | Gin            | category=Gin            |
      | Juice          | category=Juice          |

      Scenario: 3. Verify keyword search with valid catalog keyword
    Given the user navigates to the Products page
    When the user searches for product "juice"
    Then matching products should be displayed in the catalog

  Scenario: 4. Verify keyword search with another valid term
    Given the user navigates to the Products page
    When the user searches for product "gin"
    Then matching products should be displayed in the catalog

  Scenario: 5. Verify keyword search with no matching results
    Given the user navigates to the Products page
    When the user searches for product "xyznonexistent999"
    Then no products should be displayed in the catalog

  Scenario: 6. Verify combined category filter and keyword search
    Given the user navigates to the Products page
    When the user filters products by category "Accompaniments"
    And the user searches for product "gin"
    Then matching products should be displayed in the catalog


  Scenario: 7. Verify Product Details page displays all product attributes
    Given the user navigates to the Products page
    When the user opens the product "Fruit Overlays"
    Then all product details elements should be visible on the product page

   Scenario: 8. Verify Store Location dropdown and Check Stock button are visible
    Given the user navigates to the Products page
    When the user opens the first product in the catalog
    Then the store location dropdown and Check Stock button should be displayed
    And the store location dropdown should contain "London", "Paris", and "Milan"

  Scenario Outline: 9. Verify stock availability check across every store location
    Given the user navigates to the Products page
    When the user opens the product "Fruit Overlays"
    And the user checks stock availability for store "<Store>"
    Then the selected store location should be "<Store>"
    And stock availability units should be displayed in valid numeric format

    Examples:

      | Store  |
      | London |
      | Paris  |
      | Milan  |

  Scenario: 10. Verify switching store locations dynamically updates stock availability
    Given the user navigates to the Products page
    When the user opens the first product in the catalog
    And the user checks stock availability for store "London"
    Then stock availability units should be displayed in valid numeric format
    When the user checks stock availability for store "Paris"
    Then stock availability units should be displayed in valid numeric format
    When the user checks stock availability for store "Milan"
    Then stock availability units should be displayed in valid numeric format

  Scenario: 11. Verify selecting different quantities on Product Details page
    Given the user navigates to the Products page
    When the user opens the first product in the catalog
    And the user selects quantity "3"
    Then the selected quantity should be "3"

      Scenario: 12. Verify returning to Products catalog from Product Details via browser Back
    Given the user navigates to the Products page
    When the user opens the first product in the catalog
    And the user clicks Return to list
    Then the URL should contain "/catalog"


    
  Scenario: 13. Verify product search handles special characters safely
    Given the user navigates to the Products page
    When the user searches for product "@#$%^&*!"
    Then no products should be displayed in the catalog

  Scenario: 14. Verify product search with whitespace-only input does not crash
    Given the user navigates to the Products page
    When the user searches for product "   "
    Then the page body should not be empty


  Scenario: 15. Verify invalid category URL parameter displays no products
    Given the user navigates directly to path "/catalog?category=NonExistentCategory999"
    Then no products should be displayed in the catalog

  Scenario: 16. Verify invalid product ID URL handles missing product gracefully
    Given the user navigates directly to path "/catalog/product?productId=999999"
    Then the page body should not be empty

