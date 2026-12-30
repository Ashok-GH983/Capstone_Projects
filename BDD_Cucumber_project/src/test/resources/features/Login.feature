Feature: OrangeHrm Login Functionality

    Scenario: Login with valid credentials

        Given the user is on the login page
        When the user enters username "Admin" and password "admin123"
        And  the user clicks the login button
        Then the dashboard should be displayed