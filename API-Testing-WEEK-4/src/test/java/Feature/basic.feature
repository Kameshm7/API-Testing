# Author Jaiarun

Feature: CRUD Operations on Petstore

  Scenario: Create a new pet
    Given I have pet details with id, name and status
    When I send POST request to "/pet"
    Then I should get status code 200
    And response should contain pet id

  Scenario: Get pet details
    Given I have pet id
    When I send GET request to "/pet/{petId}"
    Then I should get status code 200
    And response should contain pet name

  Scenario: Update pet details
    Given I have updated pet details
    When I send PUT request to "/pet"
    Then I should get status code 200
    And response should contain updated status		

  Scenario: Delete pet
    Given I have pet id to delete
    When I send DELETE request to "/pet/{petId}"
    Then I should get status code 200
    And response should confirm deletion