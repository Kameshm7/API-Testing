Feature: Create Project using DataTable

Scenario: Single pass single data
  Given user has project details
    | createdBy  | kamesh |
    | projectName| HRM_Project_123456 |
    | status     | Created |
    | teamSize   | 0 |
  When user sends POST request
  Then user should get status code 201

Scenario: Single pass multiple data
  Given user has multiple project details
    | createdBy | projectName   | status   | teamSize |
    | kamesh      | HRM_Project45678  | Created  | 0        |
    | Ravi      | HRM_Project89108 | Ongoing  | 0        |
     |     vijay  | HRM_Project45777  | Created  | 0        |
    | sarath      | HRM_Project8490 | Ongoing  | 0        |