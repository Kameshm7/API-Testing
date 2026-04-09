Feature: CRUD Operations on Ninza HRM Project

Scenario: Create project
  Given ninza have project details
  When ninza send POST request to "/addProject"
  Then ninza response status should be 201

Scenario: Get project
  Given ninza have project id
  When ninza send GET request to "/project/{projectId}"
  Then ninza response status should be 200
  And response should contain project name

Scenario: Update project
  Given ninza have updated project details
  When ninza send PATCH request to "/project/{projectId}"
  Then ninza response status should be 200
  And response should contain updated name

Scenario: Delete project
  Given ninza have project id
  When ninza send DELETE request to "/project/{projectId}"
  Then ninza response status should be 204