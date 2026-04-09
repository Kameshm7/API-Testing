Feature: Create Employee in Ninza HRM

Background:
  Given User sets Base URI
  And User sets Content-Type as JSON

Scenario Outline: Create employee with multiple data
  Given User has employee details "<empName>" "<designation>" "<email>" "<mobileNo>" "<role>" "<username>"
  When User sends POST request to "/employees"
  Then User should get status code 201
  And Response should contain employee name "<empName>"
  And Response should contain success message

Examples:
  | empName | designation | email             | mobileNo   | role      | username |
  | Arun    | QA          | arun@test.com     | 9876543210 | Tester    | arun     |
  | Ravi    | Dev         | ravi@test.com     | 9123456780 | Developer | ravi     |