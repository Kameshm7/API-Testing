Feature: FakeRest API CRUD Operations

  Scenario: Get all books
    Given fakerest user sets base URL
    When fakerest user sends GET request to "/Books"
    Then fakerest user verifies status code is 200

  Scenario: Get book by id
    Given fakerest user sets base URL
    When fakerest user sends GET request to "/Books/1"
    Then fakerest user verifies status code is 200

  Scenario: Create book
    Given fakerest user prepares book data
    When fakerest user sends POST request to "/Books"
    Then fakerest user verifies status code is 200

  Scenario: Update book
    Given fakerest user prepares updated book data
    When fakerest user sends PUT request to "/Books/1"
    Then fakerest user verifies status code is 200

  Scenario: Delete book
    Given fakerest user sets base URL
    When fakerest user sends DELETE request to "/Books/1"
    Then fakerest user verifies status code is 200