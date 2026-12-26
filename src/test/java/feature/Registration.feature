Feature: Verify Para Bank Login and Registration Flows

Scenario: Verify registration of a new customer
Given     I open the Para Bank application
And       I click the register link
When      I Enter the customer first name "smith"
And       I Enter the customer last name "williums"
And       I Enter a valid street address "Estern Road"
And       I Enter the City "New York" and State "NY"
And       I Enter the ZIP code "10009"
And       I Enter a valid phone number "2536667385"
And       I Enter the SSN in the expected formate "4567898765"
And       I Enter a unique username "Test123"
And       I Enter a valid password "567889"
And       I Enter the same password in the confirmation field "567889"
And       I Enter the register button
Then      I  Verify the registration confirmation or resulting page
And       Click on update contact info link
And       Verify the existing details
And       click on logout button
