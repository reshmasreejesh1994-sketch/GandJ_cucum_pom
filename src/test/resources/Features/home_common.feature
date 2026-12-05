@step1
Feature: Home Page and Common Navigation Full Coverage 

    Scenario: 1. Verify Page Title, Hero Banner, and Header Links
    Given the user is on the Gin and Juice Shop home page
    Then the page title should contain "Gin & Juice Shop"
    And all header navigation links should be visible
    And the header cart badge count should be "0"
    And the home page hero banner should be displayed


  Scenario Outline: 2. Verify all top navigation menu links redirect properly 
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the "<Menu>" header link
    Then the URL should contain "<ExpectedPath>"

    Examples:

      | Menu      | ExpectedPath |  
      | Products  | /catalog     |
      | Blog      | /blog        |
      | Our story | /about       |
      | Account   | /login       |
      | Cart      | /cart        |

  Scenario: 3. Verify Brand Logo navigates back to Home Page from subpages 
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the "Products" header link
    And the user clicks the "Logo" header link
    Then the user should be on the home page root URL

  Scenario: 4. Verify Hero CTA button navigates to Products catalog 
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the View All Products button
    Then the URL should contain "/catalog"

  Scenario: 5. Verify Featured Products section and navigation to Product Details 
    Given the user is on the Gin and Juice Shop home page
    Then featured products should be displayed on the home page
    And all featured product images should load properly
    When the user clicks on the first featured product
    Then the URL should contain "/catalog/product"


  Scenario: 6. Verify Blog preview section on Home Page opens full post 
    Given the user is on the Gin and Juice Shop home page
    Then blog previews should be displayed on the home page
    When the user clicks on the first blog preview
    Then the URL should contain "/blog/post"

  Scenario: 7. Verify Footer copyright, promo banner, and Newsletter section 
    Given the user is on the Gin and Juice Shop home page
    Then the promotional coupon banner should be displayed
    And the footer copyright section should be displayed
    And the newsletter subscription section should be displayed

    Scenario Outline: 8. Verify Newsletter email validation with invalid, empty, and whitespace inputs
    Given the user is on the Gin and Juice Shop home page
    When the user submits newsletter email "<InvalidEmail>"
    Then the newsletter email validation should trigger

        Examples:

      | InvalidEmail         |
      | invalid-email-format |
      |                      |
      | [SPACES]             |

  Scenario: 9. Verify View All Blog Posts button on Home Page navigates to Blog 
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the View All Blog Posts button
    Then the URL should contain "/blog"

  Scenario: 10. Verify Newsletter subscription with valid email 
    Given the user is on the Gin and Juice Shop home page
    When the user submits newsletter email "qa.automation@example.com"
    Then the newsletter subscription confirmation should be displayed

  Scenario Outline: 11. Verify all footer navigation links redirect properly 
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the "<Menu>" footer link
    Then the URL should contain "<ExpectedPath>"

    Examples:

      | Menu      | ExpectedPath |
      | Products  | /catalog     |
      | Blog      | /blog        |
      | Our story | /about       |
     
  
  Scenario: 12. Verify browser back and forward navigation preserves page history
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the "Products" header link
    And the user clicks the "Blog" header link
    And the user navigates back in the browser
    Then the URL should contain "/catalog"
    When the user navigates forward in the browser
    Then the URL should contain "/blog"
    
  Scenario: 13. Verify browser back navigation returns to previous page 
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the "Products" header link
    And the user clicks the "Blog" header link
    And the user navigates back in the browser
    Then the URL should contain "/catalog"
    
  Scenario: 14. Verify clicking Brand Logo while already on Home Page keeps user on root URL
    Given the user is on the Gin and Juice Shop home page
    When the user clicks the "Logo" header link
    Then the user should be on the home page root URL
    And all header navigation links should be visible


