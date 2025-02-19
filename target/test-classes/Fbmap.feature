Feature: To validate the Login functionality of facebook application

Background:
Given To lunch the chrome broswer and window the maximise


Scenario: To validate login with valid username and invalid password

When To lauch of the url of the facebook application
And To pass valid username in email field
And To pass invalid password in password field
And To click the login button
And To check whether navigate to the home page or not
Then To close the browser

Scenario Outline: To validate the positive and negative combination of login functionlity

When User has to hit the facebook url
And User has to pass the data "<emaildatas>" in email field
And User has to pass the data "<passworddatas>" in password field
And User has to click login button
Then User has to close the browser

 Examples: 
      | emaildatas | passworddatas |
      | selenium@gmail.com| inmakes |
      | abc@gmail.com | 12334|
      | dfh@gmail.com | 123345|
      | vbn@gmail.com | 123346|
      | wer@gmail.com | 123347|
