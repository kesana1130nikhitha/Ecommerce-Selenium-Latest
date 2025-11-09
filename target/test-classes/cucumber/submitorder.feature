Feature: Ecommerce Website

Background: 
Given I landed on the ecommerce page
@Regression
Scenario Outline:Order an item in Ecommerce website

Given Handler login with <username> and <password>
When handler adds the item <productname> to the cart
And naviagtes to the checkout page 
Then the message "THANKYOU FOR the ORDER." got displayed 

Examples:

| username                     |    password    |    productname    |
| kesana1130nikhitha@gmail.com | Rahulshetty@11  |  ZARA COAT 3   |

