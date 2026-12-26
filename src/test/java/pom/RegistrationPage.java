package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }


    By registerLink = By.linkText("Register");

    By firstName = By.id("customer.firstName");
    By lastName = By.id("customer.lastName");
    By address = By.id("customer.address.street");
    By city = By.id("customer.address.city");
    By state = By.id("customer.address.state");
    By zipCode = By.id("customer.address.zipCode");
    By phone = By.id("customer.phoneNumber");
    By ssn = By.id("customer.ssn");

    By username = By.id("customer.username");
    By password = By.id("customer.password");
    By confirmPassword = By.id("repeatedPassword");

    By registerBtn = By.xpath("//input[@value='Register']");

    By updateContactInfo = By.linkText("Update Contact Info");

    By logoutBtn = By.linkText("Log Out");

    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterAddress(String addr) {
        driver.findElement(address).sendKeys(addr);
    }

    public void enterCity(String cityName) {
        driver.findElement(city).sendKeys(cityName);
    }

    public void enterState(String stateName) {
        driver.findElement(state).sendKeys(stateName);
    }

    public void enterZip(String zip) {
        driver.findElement(zipCode).sendKeys(zip);
    }

    public void enterPhone(String phoneNo) {
        driver.findElement(phone).sendKeys(phoneNo);
    }

    public void enterSSN(String ssnNo) {
        driver.findElement(ssn).sendKeys(ssnNo);
    }

    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void enterConfirmPassword(String cpwd) {
        driver.findElement(confirmPassword).sendKeys(cpwd);
    }

    public void clickRegisterButton() {
        driver.findElement(registerBtn).click();
    }

    public void clickUpdateContactInfo() {
        driver.findElement(updateContactInfo).click();
    }

    public void clickLogout() {
        driver.findElement(logoutBtn).click();
    }
}




