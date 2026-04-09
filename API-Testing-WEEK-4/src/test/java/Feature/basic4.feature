Feature: Create Project using DDT

Scenario Outline: Create project with multiple data
  Given ninza have a project details "<createdBy>" "<projectName>" "<status>" <teamSize>
  When ninza send POST request to the "/addProject"
  Then ninza response status must be 201
  And response should contain the  project id

Examples:
  | createdBy | projectName   | status     | teamSize |
  | kamesh       | HRM_Project_1011 | Created    | 0        |
  | Ram    | HRM_Project_2011 | Created    | 0        |
  | John      | HRM_Project_3011 | Completed  | 0        |
  | jai      | HRM_Project_4011 | Created    | 0        |
  | manish      | HRM_Project_5011 | Created    | 0        |
 | balaji      | HRM_Project_6011 | Completed  | 0        |
   | ariya      | HRM_Project_7011 | Created    | 0        |
  | vijay    | HRM_Project_8011 | Created    | 0        |
 | ajith      | HRM_Project_9011 | Completed  | 0        |