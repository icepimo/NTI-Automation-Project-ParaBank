
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class BillPayPage extends BasePage {

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[1]/td[2]/input")
    private WebElement PayeeName;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[2]/td[2]/input")
    private WebElement Address;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[3]/td[2]/input")
    private WebElement City;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[4]/td[2]/input")
    private WebElement State;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[5]/td[2]/input")
    private WebElement ZipCode;

    @FindBy(name = "payee.phoneNumber")
    private WebElement PhoneNumber;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[8]/td[2]/input")
    private WebElement AccountNumber;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[9]/td[2]/input")
    private WebElement VerifyAccount;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[11]/td[2]/input")
    private WebElement Amount;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[13]/td[2]/select")
    private WebElement FromAccount;

    @FindBy(xpath = "//*[@id=\"billpayForm\"]/form/table/tbody/tr[14]/td[2]/input")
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

        PayeeName.sendKeys(name);
        Address.sendKeys(address);
        City.sendKeys(city);
        State.sendKeys(state);
        ZipCode.sendKeys(zip);
        PhoneNumber.sendKeys(phone);
        AccountNumber.sendKeys(account);
        VerifyAccount.sendKeys(verifyAccount);
        Amount.sendKeys(amount);

        Select accountSelect = new Select(FromAccount);
        accountSelect.selectByIndex(0);

        SendPaymentButton.click();
    }

    public String getConfirmationMessage() {
        return ConfirmationMessage.getText();
    }
}
