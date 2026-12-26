package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class FindTransactionsPage extends BasePage {


    @FindBy (xpath = "//select[@id='accountId']")
    private WebElement acoountDropDown;
    Select select = new Select(acoountDropDown);
    @FindBy (xpath = "//input[@id='transactionId']")
    private WebElement transactionId;
    @FindBy (xpath = "//button[@id='findById']")
    private WebElement findByIdButton;
    @FindBy (xpath = "//input[@id='transactionDate']")
    private WebElement transactionDate;
    @FindBy (xpath = "//button[@id='findByDate']")
    private WebElement findByDateButton;
    @FindBy (xpath = "//input[@id='fromDate']")
    private WebElement fromDate;
    @FindBy (xpath = "//input[@id='toDate']")
    private WebElement toDate;
    @FindBy (xpath = "//button[@id='findByDateRange']")
    private WebElement findByDateRangeButton;
    @FindBy (xpath = "//input[@id='amount']")
    private WebElement amount;
    @FindBy (xpath = "//button[@id='findByAmount']")
    private WebElement findByAmount;
    @FindBy (xpath = "//span[@id='transactionIdError']")
    private WebElement transactionIdError;


    public FindTransactionsPage(WebDriver driver) {
        super(driver);
    }

    public  void transactionId(String actionId , int index)
    {
        select.selectByIndex(index);
        transactionId.sendKeys(actionId);
        findByIdButton.click();
    }
    public void transactionDate(String actionDate , int index){
        select.selectByIndex(index);
        transactionDate.sendKeys(actionDate);
        findByDateButton.click();
    }
    public void transactionRange(String actionFromDate, String actionToDate , int index){
        select.selectByIndex(index);
        fromDate.sendKeys(actionFromDate);
        toDate.sendKeys(actionToDate);
        findByDateRangeButton.click();
    }
    public void transactionAmount(String actionAmount , int index){
        select.selectByIndex(index);
        amount.sendKeys(actionAmount);
        findByAmount.click();
    }

    public void IdClick(){
        findByIdButton.click();
    }

    public String transactionIdError(){
        return transactionIdError.getText();
    }

}
