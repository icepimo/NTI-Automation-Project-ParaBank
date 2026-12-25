package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class TransferFundsPage extends  BasePage {

    @FindBy (xpath = "//input[@id='amount']")
    private WebElement amount;
    @FindBy (xpath = "//select[@id='fromAccountId']")
    private WebElement fromAccountId;
    Select s1 =  new Select(fromAccountId);
    @FindBy (xpath = "//select[@id='toAccountId']")
    private WebElement toAccountId;
    Select s2 =  new Select(toAccountId);
    @FindBy (xpath = "//input[@value='Transfer']")
    private WebElement transferFundsButton;
    @FindBy (xpath = "//h1[normalize-space()='Transfer Complete!']")
    private WebElement transferCompleteAssert;


    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    public void transferFunds(int amount1 , int index) {
        amount.sendKeys(String.valueOf(amount1));
        s1.selectByIndex(index);
        s2.selectByIndex(index);
        transferFundsButton.click();
        transferCompleteAssert.isDisplayed();
    }
}
