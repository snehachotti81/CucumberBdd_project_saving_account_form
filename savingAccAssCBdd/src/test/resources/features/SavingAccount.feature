Feature: Saving Bank Account Form

  Scenario: Create saving account successfully
    Given user is on saving account page
    When user fills account form with 
      | fullname    | fathername | occupation | companyname | dob        | email             | phone       | address   | idProof   | accountType     | initialDeposit |
      | Deep Shikha  | Pankaj Kumar  | Engineer   | CCL    | 1999-09-02 | deep@gmail.com    | 9876543210  | Ranchi    | A123456   | Regular Savings | 5000           |
    And user submits the form
    Then user should see a success message
Scenario: Create saving account with invalid email
    Given user is on saving account page
    When user fills account form with
      | fullname   | fathername | occupation | companyname | dob        | email      | phone      | address | idProof | accountType     | initialDeposit |
      | Sheron Dae | Kumar Sr.  | Engineer   | ABC Corp    | 1990-05-15 | sheron@gmail | 9876543210 | Mumbai  | A123456 | Regular Savings | 5000           |
    And user submits the form
    Then user should see an error message

  Scenario: Create saving account with empty mandatory fields
    Given user is on saving account page
    When user fills account form with
      | fullname | fathername | occupation | companyname | dob | email | phone | address | idProof | accountType | initialDeposit |
      |          | Kumar Sr.  | Engineer   | ABC Corp    | 1990-05-15 | alice@gmail.com | 9876543210 | Mumbai  | A123456 | Regular Savings | 5000           |
    And user submits the form
    Then user should see an error message