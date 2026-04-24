package rahulshettyacademy.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class RegistrationPage extends AbstractComponent {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "firstName")
    WebElement firstNameField;

    @FindBy(id = "lastName")
    WebElement lastNameField;

    @FindBy(id = "userEmail")
    WebElement emailField;

    @FindBy(id = "userMobile")
    WebElement mobileField;

    @FindBy(css = "select[formcontrolname='occupation']")
    WebElement occupationDropdown;

    @FindBy(css = "input[formcontrolname='gender'][value='Male']")
    WebElement genderMaleRadio;

    @FindBy(css = "input[formcontrolname='gender'][value='Female']")
    WebElement genderFemaleRadio;

    @FindBy(id = "userPassword")
    WebElement passwordField;

    @FindBy(id = "confirmPassword")
    WebElement confirmPasswordField;

    @FindBy(css = "input[formcontrolname='required']")
    WebElement ageConfirmationCheckbox;

    @FindBy(id = "login")
    WebElement registerButton;

    @FindBy(css = ".alert-success")
    WebElement successMessage;

    @FindBy(css = ".alert-danger")
    WebElement errorMessage;

    public void goTo() {
        driver.get("https://rahulshettyacademy.com/client/register");
    }

    public void registerUser(String firstName, String lastName, String email, String mobile,
            String occupationValue, String gender, String password, String confirmPassword,
            boolean acceptAgeConfirmation) {
        firstNameField.sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        emailField.sendKeys(email);
        mobileField.sendKeys(mobile);
        selectOccupation(occupationValue);
        selectGender(gender);
        passwordField.sendKeys(password);
        confirmPasswordField.sendKeys(confirmPassword);
        if (acceptAgeConfirmation && !ageConfirmationCheckbox.isSelected()) {
            ageConfirmationCheckbox.click();
        }
        registerButton.click();
    }

    private void selectOccupation(String occupationValue) {
        occupationDropdown.click();
        new org.openqa.selenium.support.ui.Select(occupationDropdown).selectByVisibleText(occupationValue);
    }

    private void selectGender(String gender) {
        if (gender.equalsIgnoreCase("Male")) {
            genderMaleRadio.click();
        } else if (gender.equalsIgnoreCase("Female")) {
            genderFemaleRadio.click();
        }
    }

    public String getSuccessMessage() {
        waitForWebElementToAppear(successMessage);
        return successMessage.getText();
    }

    public String getErrorMessage() {
        waitForWebElementToAppear(errorMessage);
        return errorMessage.getText();
    }
}
