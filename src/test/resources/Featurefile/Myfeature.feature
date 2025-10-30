Feature: Login feature in FB

Scenario Outline:  Valid login feature with valid input
Given Brower lauches in FB login page
When I have entered username  "<username>" in the login page
And I have entered passwords  "<password>" in the login page
And I have clicked login button
Then Successfully logined
Examples:
|username|password|
|standard_user|secret_sauce|
|locked_out_user|secret_sauce|
|problem_user|secret_sauce|
|performance_glitch_user|secret_sauce|

