@tag
Feature: Purchase the order from ecommerce website 

@tag
Scenario Outline: Positive Test of submitting the order

Given Logged in with username <name> and password <password>
When User logs in
Then Product should be displayed

    Examples:
    | name                          | password      |
    | seleniumframework123@test.com | Test@123      |