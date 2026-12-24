package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class AccountDetailsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement titleElement;

    @FindBy(id = "accountId")
    private WebElement accountIdElement;

    @FindBy(id = "accountType")
    private WebElement accountTypeElement;

    @FindBy(id = "balance")
    private WebElement balanceElement;

    @FindBy(id = "availableBalance")
    private WebElement availableBalanceElement;

    @FindBy(id = "month")
    private WebElement monthElement;

    @FindBy(id = "transactionType")
    private WebElement transactionTypeElement;

    @FindBy(className = "button")
    private WebElement submitButton;

    @FindBy(id = "noTransactions")
    private WebElement noTransactionsElement;

    @FindBy(xpath = "//*[@id=\"transactionTable\"]/thead/tr")
    private List<WebElement> transactionTableElement;

    @FindBy(xpath = "//*[@id=\"transactionTable\"]/tbody/tr[1]")
    private List<WebElement> transactionRowElement;

    public AccountDetailsPage(WebDriver driver, WebDriverWait wait) {
        super(driver);
    }

    public String GetTitle() {
        return titleElement.getText();
    }

    public String GetAccountId() {
      return accountIdElement.getText();
    }

    public String GetAccountType() {
        return accountTypeElement.getText();
    }

    public String GetBalance() {
        return balanceElement.getText();
    }

    public String GetAvailableBalance() {
        return availableBalanceElement.getText();
    }

    public void GetMonth(String month) {
        Select monthSelect = new Select(monthElement);
        monthSelect.selectByVisibleText(month);
    }

    public void GetTransactionType(String transactionType) {
      Select transactionTypeSelect = new Select(transactionTypeElement);
      transactionTypeSelect.selectByVisibleText(transactionType);
    }

    public void clickSubmitButton() {
        submitButton.click();
    }

    public String GetNoTransactions() {
        return noTransactionsElement.getText();
    }

    //

    public void columns_size(){
        System.out.println(transactionTableElement.size());
    }
    public void ROWS_size(){
        System.out.println(transactionRowElement.size());
    }


    public void print_the_number_of_columns(){
        for (WebElement clumns : transactionTableElement) {
            System.out.println(clumns.getText());
        }
    }

    public void print_the_number_of_rows(){
        for (WebElement rows :transactionRowElement) {
            for (WebElement cell : rows.findElements(By.tagName("td"))) {
                System.out.println(cell.getText());
            }
            System.out.println("-----");
        }
    }

    public void clickFundsTransferSent(int number){
        By link = By.xpath("(//table[@id='transactionTable']//a[normalize-space()='Funds Transfer Sent'])["
                + number + "]");
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
    }


}
