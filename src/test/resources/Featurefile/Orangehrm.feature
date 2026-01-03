Feature: OrangeHRM Login Funtionality

Scenario: User need to login orangeHRM page with valid credentials

Given User need to open the OrangeHRM url in Microsoft edge browser
When User need to enter username "Admin" 
And User need to enter password "admin123"
And user need to click the login button
Then user should endup with OrangeHRM dashboard page 

Scenario: User need to login orangeHRM page with invalid credentials

Given User need to open the OrangeHRM url in Microsoft edge browser
When User need to enter username "<Username>" 
And User need to enter password "<password>"
And user need to click the login button
Then user should endup with OrangeHRM error page

|Username|password|
|kavi|kavi123|
|agal|agal123|
|anu|anu123|
