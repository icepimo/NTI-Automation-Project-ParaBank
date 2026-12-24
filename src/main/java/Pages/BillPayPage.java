
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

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

    @FindBy(xpath = "//*[@id=\"75a3fa30-74cb-413d-9433-894411bbcb6b\"]")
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

    public BillPayPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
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

        SendPaymentButton.click();
    }
}
