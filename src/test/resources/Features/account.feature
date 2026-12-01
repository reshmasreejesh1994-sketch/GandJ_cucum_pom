@step4
Feature: Account and Authentication Full Coverage

  Scenario: 1. Verify Login page displays username field and submit button
    Given the user navigates to the Account login page
    Then the login form should be displayed

  Scenario: 2. Verify successful login with valid credentials
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    Then the user should be logged into the My Account dashboard

  Scenario: 3. Verify login fails with invalid username
    Given the user navigates to the Account login page
    When the user enters invalid username "nonexistent_user_999"
    Then a login error or login page state should be displayed

  Scenario: 4. Verify login fails with valid username and invalid password
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "wrong_password_123"
    Then a login error or login page state should be displayed

  Scenario: 5. Verify empty username triggers required field validation
    Given the user navigates to the Account login page
    When the user submits the login form without entering a username
    Then the username required field validation should trigger

    Scenario: 6. Verify unauthenticated direct access to My Account redirects to Home Page
    Given the user is on the Gin and Juice Shop home page
    When the user navigates directly to the My Account URL
    Then the user should be on the home page root URL


  Scenario: 7. Verify user can log out from My Account dashboard
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    And the user logs out of the account
    Then the URL should not contain "/my-account"

      Scenario: 8. Verify clicking My account when logged out navigates to Login page
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the "My account" header link
    Then the URL should contain "/login"

  Scenario: 9. Verify clicking My account when logged in navigates to My Account page
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    And the user clicks the "Products" header link
    And the user clicks the "My account" header link
    Then the URL should contain "/my-account"
    And the user should be logged into the My Account dashboard
    
      Scenario: 10. Verify login fails with uppercase username case mismatch
    Given the user navigates to the Account login page
    When the user enters invalid username "CARLOS"
    Then a login error or login page state should be displayed

  Scenario: 11. Verify login fails with whitespace-padded username
    Given the user navigates to the Account login page
    When the user enters invalid username " carlos "
    Then a login error or login page state should be displayed

  Scenario: 12. Verify browser back after logout does not restore authenticated session
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    And the user logs out of the account
    And the user navigates back in the browser
    And the user navigates directly to the My Account URL
    Then the user should be on the home page root URL
    
      Scenario: 13. Verify My Account page displays Order History section
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    Then the My Account page should display the order history section

  Scenario: 14. Verify placing an order and viewing Order Details from My Account
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    And the user navigates to the Products page
    And the user filters products by category "Accompaniments"
    And the user opens the product "Fruit Overlays"
    And the user selects quantity "1" and clicks Add to Cart
    And the user navigates to the Cart page
    And the user clicks Place Order
    And the user clicks the "My account" header link
    And the user opens the first order from My Account order history
    Then the Order Details page should display order summary and total

  Scenario: 15. Verify Our promise link on My Account page navigates properly
    Given the user navigates to the Account login page
    When the user logs in with username "carlos" and password "hunter2"
    Then the Our promise link should be displayed on the My Account page
    When the user clicks the Our promise link on the My Account page
    Then the page body should not be empty


