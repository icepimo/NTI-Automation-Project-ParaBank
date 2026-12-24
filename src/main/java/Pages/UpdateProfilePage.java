
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UpdateProfilePage extends BasePage {

    // Variables and Locators

    @FindBy(xpath = "//*[@id=\"customer.firstName\"]")
    private WebElement FirstName;

    @FindBy(xpath = "//*[@id=\"customer.lastName\"]")
    private WebElement LastName;

    @FindBy(xpath = "//*[@id=\"customer.address.street\"]")
    private WebElement Address;

    @FindBy(xpath = "//*[@id=\"customer.address.city\"]")
    private WebElement City;

    @FindBy(xpath = "//*[@id=\"customer.address.state\"]")
    private WebElement State;

    @FindBy(xpath = "//*[@id=\"customer.address.zipCode\"]")
    private WebElement ZipCode;

    @FindBy(xpath = "//*[@id=\"customer.phoneNumber\"]")
    private WebElement PhoneNumber;

    @FindBy(xpath = "//*[@id=\"updateProfileForm\"]/form/table/tbody/tr[8]/td[2]/input")
    private WebElement UpdateProfileButton;

    // Constructor
    public UpdateProfilePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    // Update Profile Method
    public void UpdateProfile(String FN, String LN, String ADD,
                              String CY, String ST, String ZIP, String PHONE) {

        FirstName.clear();
        FirstName.sendKeys(FN);

        LastName.clear();
        LastName.sendKeys(LN);

        Address.clear();
        Address.sendKeys(ADD);

        City.clear();
        City.sendKeys(CY);

        State.clear();
        State.sendKeys(ST);

        ZipCode.clear();
        ZipCode.sendKeys(ZIP);

        PhoneNumber.clear();
        PhoneNumber.sendKeys(PHONE);

        UpdateProfileButton.click();
    }
}
