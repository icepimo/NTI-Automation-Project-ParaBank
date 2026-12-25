package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.StaleElementReferenceException;

import java.util.ArrayList;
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

    @FindBy(xpath = "//input[@value='Go']")
    private WebElement submitButton;

    @FindBy(id = "noTransactions")
    private WebElement noTransactionsElement;

    private By transactionHeaders =
            By.xpath("//table[@id='transactionTable']/thead/tr/th");

    private By transactionRows =
            By.xpath("//table[@id='transactionTable']/tbody/tr");

    public AccountDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String GetTitle() {
        wait.until(driver -> !titleElement.getText().trim().isEmpty());
        return titleElement.getText();
    }

    public String GetAccountId() {
        wait.until(driver -> !accountIdElement.getText().trim().isEmpty());
      return accountIdElement.getText();
    }

    public String GetAccountType() {
        wait.until(driver -> !accountTypeElement.getText().trim().isEmpty());
        return accountTypeElement.getText();
    }

    public String GetBalance() {
        wait.until(driver -> !balanceElement.getText().trim().isEmpty());
        return balanceElement.getText();
    }

    public String GetAvailableBalance() {
        wait.until(driver -> !availableBalanceElement.getText().trim().isEmpty());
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
        wait.until(driver -> !noTransactionsElement.getText().trim().isEmpty());
        return noTransactionsElement.getText();
    }



    public int columns_size() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(transactionHeaders));
        return driver.findElements(transactionHeaders).size();
    }

    public int ROWS_size() {
        return driver.findElements(transactionRows).size();
    }

    public List<String> Print_the_headers_of_the_table() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(transactionHeaders));

        List<String> headers = new ArrayList<>();

        for (WebElement column : driver.findElements(transactionHeaders)) {
            headers.add(column.getText().trim());
        }

        return headers;
    }

    public List<List<String>> getTableData() {

        return wait.ignoring(StaleElementReferenceException.class)
                .until(driver -> {

                    List<List<String>> tableData = new ArrayList<>();

                    List<WebElement> rows = driver.findElements(transactionRows);

                    for (WebElement row : rows) {

                        List<String> rowData = new ArrayList<>();

                        List<WebElement> cells =
                                row.findElements(By.tagName("td"));

                        for (WebElement cell : cells) {
                            rowData.add(cell.getText().trim());
                        }

                        tableData.add(rowData);
                    }

                    return tableData;
                });
    }

    public void clickFundsTransferSent(int number){
        By link = By.xpath("(//table[@id='transactionTable']//a[normalize-space()='Funds Transfer Sent'])["
                + number + "]");
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
    }




}
