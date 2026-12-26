package stepDef;

import driversetup.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pom.RegistrationPage;

public class RegistrationSteps {

    WebDriver driver;
    RegistrationPage registrationPage;

    @Given("I open the Para Bank application")
    public void open_application() {

        driver = DriverFactory.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        registrationPage = new RegistrationPage(driver);
    }

    @And("I click the register link")
    public void click_register_link() {
        registrationPage.clickRegisterLink();
    }

    @When("I Enter the customer first name {string}")
    public void enter_first_name(String fname) {
        registrationPage.enterFirstName(fname);
    }

    @And("I Enter the customer last name {string}")
    public void enter_last_name(String lname) {
        registrationPage.enterLastName(lname);
    }

    @And("I Enter a valid street address {string}")
    public void enter_address(String address) {
        registrationPage.enterAddress(address);
    }

    @And("I Enter the City {string} and State {string}")
    public void enter_city_state(String city, String state) {
        registrationPage.enterCity(city);
        registrationPage.enterState(state);
    }

    @And("I Enter the ZIP code {string}")
    public void enter_zipcode(String zip) {
        registrationPage.enterZip(zip);
    }

    @And("I Enter a valid phone number {string}")
    public void enter_phone(String phone) {
        registrationPage.enterPhone(phone);
    }

    @And("I Enter the SSN in the expected formate {string}")
    public void enter_ssn(String ssn) {
        registrationPage.enterSSN(ssn);
    }

    @And("I Enter a unique username {string}")
    public void enter_username(String username) {
        registrationPage.enterUsername(username);
    }

    @And("I Enter a valid password {string}")
    public void enter_password(String password) {
        registrationPage.enterPassword(password);
    }

    @And("I Enter the same password in the confirmation field {string}")
    public void confirm_password(String password) {
        registrationPage.enterConfirmPassword(password);
    }

    @And("I Enter the register button")
    public void click_register_button() {
        registrationPage.clickRegisterButton();
    }

    @Then("I Verify the registration confirmation or resulting page")
    public void verify_registration() {

        String actualText = driver.getPageSource();

        Assert.assertTrue(
                actualText.contains("Your account was created successfully"));
    }

    @And("Click on update contact info link")
    public void click_update_contact_info() {

        registrationPage.clickUpdateContactInfo();
    }

    @And("Verify the existing details")
    public void verify_existing_details() {

        String firstName =
                driver.findElement(
                                org.openqa.selenium.By.id("customer.firstName"))
                        .getAttribute("value");

        Assert.assertEquals("smith", firstName);
    }

    @And("click on logout button")
    public void logout() {

        registrationPage.clickLogout();
    }
}






