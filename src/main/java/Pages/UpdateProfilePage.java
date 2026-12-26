
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UpdateProfilePage extends BasePage {

    @FindBy(name = "customer.firstName")
    private WebElement FirstName;

    @FindBy(name = "customer.lastName")
    private WebElement LastName;

    @FindBy(name = "customer.address.street")
    private WebElement Address;

    @FindBy(name = "customer.address.city")
    private WebElement City;

    @FindBy(name = "customer.address.state")
    private WebElement State;

    @FindBy(name = "customer.address.zipCode")
    private WebElement ZipCode;

    @FindBy(name = "customer.phoneNumber")
    private WebElement PhoneNumber;

    @FindBy(xpath = "//*[@id='updateProfileForm']/form/table/tbody/tr[8]/td[2]/input")
    private WebElement UpdateButton;


    // Constructor

    public UpdateProfilePage(WebDriver driver) {
        super(driver);
    }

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

        UpdateButton.click();
    }

    public String getFirstName() {
        return FirstName.getAttribute("value");
    }

    public String getLastName() {
        return LastName.getAttribute("value");
    }

    public String getAddress() {
        return Address.getAttribute("value");
    }

    public String getCity() {
        return City.getAttribute("value");
    }

    public String getState() {
        return State.getAttribute("value");
    }

    public String getZipCode() {
        return ZipCode.getAttribute("value");
    }

    public String getPhoneNumber() {
        return PhoneNumber.getAttribute("value");
    }
}
