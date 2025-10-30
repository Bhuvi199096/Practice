Feature: Orange HRM Page Functionality check 

Scenario: Login the page with valida credentials
Given User is on Ornage HRM page
When User enters the Username on Login page
And User enters the Password on Login page
And User clicks on Login Button in Login page
Then User should see the Home Page
 