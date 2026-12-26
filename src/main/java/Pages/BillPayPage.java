
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class BillPayPage extends BasePage {

    @FindBy(name = "payee.name")
    private WebElement PayeeName;

    @FindBy(name = "payee.address.street")
    private WebElement Address;

    @FindBy(name = "payee.address.city")
    private WebElement City;

    @FindBy(name = "payee.address.state")
    private WebElement State;

    @FindBy(name = "payee.address.zipCode")
    private WebElement ZipCode;

    @FindBy(name = "payee.phoneNumber")
    private WebElement PhoneNumber;

    @FindBy(name = "payee.accountNumber")
    private WebElement AccountNumber;

    @FindBy(name = "verifyAccount")
    private WebElement VerifyAccount;

    @FindBy(name = "amount")
    private WebElement Amount;

    @FindBy(name = "fromAccountId")
    private WebElement FromAccount;

    @FindBy(xpath = "//*[@id='billpayForm']/form/table/tbody/tr[14]/td[2]/input")
    private WebElement SendPaymentButton;

    @FindBy(xpath = "//h1[@class='title']")
    private WebElement ConfirmationMessage;

    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    public void PayBill(String name, String address, String city,
                        String state, String zip, String phone,
                        String account, String verifyAccount,
                        String amount) {

        PayeeName.clear();
        PayeeName.sendKeys(name);

        Address.clear();
        Address.sendKeys(address);

        City.clear();
        City.sendKeys(city);

        State.clear();
        State.sendKeys(state);

        ZipCode.clear();
        ZipCode.sendKeys(zip);

        PhoneNumber.clear();
        PhoneNumber.sendKeys(phone);

        AccountNumber.clear();
        AccountNumber.sendKeys(account);

        VerifyAccount.clear();
        VerifyAccount.sendKeys(verifyAccount);

        Amount.clear();
        Amount.sendKeys(amount);

        Select accountSelect = new Select(FromAccount);
        accountSelect.selectByIndex(0);

        // Print field values before submitting
        System.out.println("========== BILL PAYMENT DATA ==========");
        System.out.println("Payee Name: " + PayeeName.getAttribute("value"));
        System.out.println("Address: " + Address.getAttribute("value"));
        System.out.println("City: " + City.getAttribute("value"));
        System.out.println("State: " + State.getAttribute("value"));
        System.out.println("Zip Code: " + ZipCode.getAttribute("value"));
        System.out.println("Phone: " + PhoneNumber.getAttribute("value"));
        System.out.println("Account: " + AccountNumber.getAttribute("value"));
        System.out.println("Verify Account: " + VerifyAccount.getAttribute("value"));
        System.out.println("Amount: " + Amount.getAttribute("value"));
        System.out.println("From Account: " +
                accountSelect.getFirstSelectedOption().getText());
        System.out.println("=======================================");

        SendPaymentButton.click();
    }

    public String getConfirmationMessage() {
        return ConfirmationMessage.getText();
    }
}
