@step3
Feature: Blog and Our Story Pages Full Coverage

  # Covers TC-BL-01, TC-BL-02, TC-BL-03, & TC-BL-04
  Scenario: 1. Verify Blog listing page displays title, post cards, and loaded thumbnails
    Given the user navigates to the Blog page
    Then the page title should contain "Blog"
    And the blog page should display post cards with titles
    And all blog images should load properly
    
  # Covers TC-BL-06, TC-BL-07, & TC-BL-12
  Scenario Outline: 2. Verify Blog keyword search with valid and whitespace-padded terms
    Given the user navigates to the Blog page
    When the user searches the blog for "<Keyword>"
    Then matching blog posts should be displayed

    Examples:

      | Keyword |
      | gin     |
      | juice   |
      | gin     |


  Scenario: 3. Verify Blog keyword search with no matching results 
    Given the user navigates to the Blog page
    When the user searches the blog for "xyznonexistent999"
    Then no blog posts should be displayed

  Scenario: 4. Verify opening a blog post displays full article heading, image, and body 
    Given the user navigates to the Blog page
    When the user opens the first blog post
    Then the full blog article content should be displayed

  Scenario Outline: 5. Verify opening specific blog articles by title 
    Given the user navigates to the Blog page
    When the user opens the blog post titled "<PostTitle>"
    Then the URL should contain "/blog/post"
    And the full blog article content should be displayed

    Examples:

      | PostTitle     |
      | A Hairy Day   |
      | The Complaint |

  Scenario: 6. Verify navigating back to Blog listing from an article 
    Given the user navigates to the Blog page
    When the user opens the first blog post
    And the user navigates back to the Blog listing
    Then the URL should contain "/blog"

   # Covers TC-BL-23, TC-BL-24, TC-BL-26, & TC-BL-27
  Scenario: 7. Verify Our Story page content and cross-navigation to Products and Blog
    Given the user navigates to the Our story page
    Then the Our story page should display heading and story content
    When the user clicks the "Products" header link
    Then the URL should contain "/catalog"
    When the user clicks the "Our story" header link
    And the user clicks the "Blog" header link
    Then the URL should contain "/blog"
    
  Scenario: 8. Verify Blog search with special characters returns no posts 
    Given the user navigates to the Blog page
    When the user searches the blog for "!@#$%^&*"
    Then no blog posts should be displayed

  Scenario: 9. Verify Blog search with whitespace-padded keyword does not crash 
    Given the user navigates to the Blog page
    When the user searches the blog for "   "
    Then the page body should not be empty

  # Covers TC-BL-08 (Keyboard ENTER submission)
  Scenario: 10. Verify Blog search submits properly using keyboard Enter key
    Given the user navigates to the Blog page
    When the user searches the blog for "gin" using Enter key
    Then matching blog posts should be displayed
    
    # Covers TC-BL-20 (Browser Back) & TC-BL-22 (Non-numeric postId)
  Scenario: 11. Verify Browser Back from blog article and non-numeric postId parameter safety
    Given the user navigates to the Blog page
    When the user opens the first blog post
    And the user navigates back in the browser
    Then the URL should contain "/blog"
    When the user navigates directly to path "/blog/post?postId=abc"
    Then the page body should not be empty

   