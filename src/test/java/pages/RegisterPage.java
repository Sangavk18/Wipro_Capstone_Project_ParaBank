package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "customer.firstName")
    WebElement firstName;

    @FindBy(id = "customer.lastName")
    WebElement lastName;

    @FindBy(id = "customer.address.street")
    WebElement address;

    @FindBy(id = "customer.address.city")
    WebElement city;

    @FindBy(id = "customer.address.state")
    WebElement state;

    @FindBy(id = "customer.address.zipCode")
    WebElement zip;

    @FindBy(id = "customer.phoneNumber")
    WebElement phone;

    @FindBy(id = "customer.ssn")
    WebElement ssn;

    @FindBy(id = "customer.username")
    WebElement username;

    @FindBy(id = "customer.password")
    WebElement password;

    @FindBy(id = "repeatedPassword")
    WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Register']")
    WebElement registerBtn;

    public void registerUserFromDB(String[] data) {
        firstName.sendKeys(data[0]);
        lastName.sendKeys(data[1]);
        address.sendKeys(data[2]);
        city.sendKeys(data[3]);
        state.sendKeys(data[4]);
        zip.sendKeys(data[5]);
        phone.sendKeys(data[6]);
        ssn.sendKeys(data[7]);
        username.sendKeys(data[8]);
        password.sendKeys(data[9]);
        confirmPassword.sendKeys(data[9]);
        registerBtn.click();
    }
}