Feature:This is a login feature

Scenario:validate the facebook login feature with valid username and invalid password
Given user should on login page
When user enter valid username "6281420080"
And user enter invalid password "123$AbcD"
And user click on login
Then user can see error message password incorrect

Scenario:validate the facebook login feature with invalid username and valid password
Given user should on login page
When user enter invalid username "628142"
And user enter valid password "nakuteliyadu"
And user click on login
Then user can navigate to next page 

Scenario:validate the facebook login feature with valid username and valid password
Given user should on login page
When user enter valid username "6281420080"
And user enter valid password "nakuteliyadu"
And user click on login
Then user can navigate to next page

Scenario:validate the facebook login feature with invalid username and invalid password
Given user should on login page
When user enter invalid username "testing@"
And user enter valid password "nakuteliyadu"
And user click on login
Then user can see error message email

Scenario:validate the facebook login feature with empty username and empty password clicking on login button
Given user should on login page
And user click on login
Then user can see error message email

@SIT
Scenario Outline: Validate the login functionality with valid username and password
Given user should on login page
When user enter valid usernamemethod "<username>"
And user enter valid passwordmethod "<password>"
And user click on login
 
 Examples: 
|username|password|
|kphp@gmailcom|P32a4#$$$|
|selenium@gmaillcom|P34$dTet|