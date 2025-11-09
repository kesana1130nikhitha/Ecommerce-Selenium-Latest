Feature: Error message validation

@Regression
Scenario Outline:Validate error message on login page 

Given I landed on the ecommerce page
When Handler login with <username> and <password>
Then "Incorrect email or password." error message is displayed

Examples:
|   username    | password   |   
|  kesana1130nikhitha@gmail.com  | Raulshetty@11  |

