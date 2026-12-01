@step3
Feature: Blog and Our Story Pages Full Coverage

  Scenario: 1. Verify Blog listing page displays blog post cards
    Given the user navigates to the Blog page
    Then the blog page should display post cards with titles

  Scenario: 2. Verify Blog keyword search with matching term
    Given the user navigates to the Blog page
    When the user searches the blog for "gin"
    Then matching blog posts should be displayed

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

  Scenario: 7. Verify Our Story page loads brand narrative content
    Given the user navigates to the Our story page
    Then the Our story page should display heading and story content
    
    
  Scenario: 8. Verify Blog search with special characters returns no posts
    Given the user navigates to the Blog page
    When the user searches the blog for "!@#$%^&*"
    Then no blog posts should be displayed

  Scenario: 9. Verify Blog search with whitespace-padded keyword does not crash
    Given the user navigates to the Blog page
    When the user searches the blog for "   "
    Then the page body should not be empty

  Scenario: 10. Verify invalid blog post ID URL handles missing post gracefully
    Given the user navigates directly to path "/blog/post?postId=999999"
    Then the page body should not be empty

