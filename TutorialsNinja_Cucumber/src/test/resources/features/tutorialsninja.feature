Feature: TutorialsNinja Testing

Scenario: Registration completed

Given user opens TutorialsNinja website
When user clicks on My Account and Register
And user enters registration details
Then registration should be completed


Scenario: Login successful

Given user opens TutorialsNinja website
When user clicks on My Account and Login
And user enters valid email and password
Then login should be successful


Scenario: Product searched successfully

Given user opens TutorialsNinja website
When user searches product "iPhone"
Then product should be displayed


Scenario: Product added to cart

Given user opens TutorialsNinja website
When user searches product "iPhone"
And user adds product to cart
Then product should be added to cart


Scenario: Logout successful

Given user opens TutorialsNinja website
When user clicks on My Account and Login
And user enters valid email and password
And user logout from account
Then logout should be successful