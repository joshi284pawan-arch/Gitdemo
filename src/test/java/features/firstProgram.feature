Feature: Application Login

Scenario: Admin page default login

Given User is on NetBanking landing page
When user login into application
Then Home page is displayed
And Cards are displayed