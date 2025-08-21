Feature: register a patient and assign care team and book homecareattendent appointment

  Scenario: book homecareattendent appointment and assign carer
    Given navigates to the NH url "https://customer.nanohealthplan.com/users/sign_in"
    Then enter email4 "Sunilkhc@nh.com" password4 "Chakra@1"
    And signin button was clicked
    And delete the existing elder from the cdpadmin role and click on the brand logo to change role
    Then selecting the profile for manager role
    And click on register elder icon for register new elder
    Then enter the details for the elder registration
    And click on the submit button to register elder
    When elder is registered then patient profile will be opened
    Then assing care team from the patient profile through care team icon
    And book the home care attendant appointment to the registered elder
