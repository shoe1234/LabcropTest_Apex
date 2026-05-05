Feature: Labcorp Job Search

  Scenario: Validate job details and apply flow
    Given I open the Labcorp website
    When I navigate to Careers page
    And I search for "QA Test Automation Developer"
    And I select a job from results
    Then I validate job details
    When I click Apply Now
    Then I validate job details on apply page
    And I return to job search