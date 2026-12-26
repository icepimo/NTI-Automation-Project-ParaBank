package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

public class AccountsOverviewPage extends BasePage{

    @FindBy(xpath = "/html[1]/body[1]/div[1]/div[3]/div[2]/div[1]/div[1]/h1[1]")
            private WebElement accountsOverview;

    @FindBy(xpath = "//*[@id=\"accountTable\"]/thead/tr/th")
            private List<WebElement> accountsOverviewColumns;

    @FindBy(xpath = "//*[@id=\"accountTable\"]/tbody/tr")
            private List<WebElement> accountsOverviewRows;

    @FindBy(css = "#accountTable tbody td a")
            private List<WebElement> accountLinks;

    @FindBy(css = "#accountTable tbody td a")
            private WebElement firstAccount;





  public   AccountsOverviewPage(WebDriver driver){
        super(driver);
    }

    public String returnOverviewPageTitle(){
        return accountsOverview.getText();
    }

    public int Columns_size(){
        return accountsOverviewColumns.size();
    }

    public int ROWS_size(){
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='accountTable']/tbody/tr")));
        return accountsOverviewRows.size();
    }

    public List<String> Print_the_headers_of_the_table() {
        List<String> headers = new ArrayList<>();

        for (WebElement columns : accountsOverviewColumns) {
            headers.add(columns.getText());
        }

        return headers;
    }

    public List<List<String>> getTableData() {


        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='accountTable']/tbody/tr")));

        List<List<String>> tableData = new ArrayList<>();

        for (WebElement row : accountsOverviewRows) {

            List<String> rowData = new ArrayList<>();

            for (WebElement cell : row.findElements(By.tagName("td"))) {
                rowData.add(cell.getText().trim());
            }

            tableData.add(rowData);
        }

        return tableData;
    }

    public void clickFirstAccount(){
        wait.until(ExpectedConditions.elementToBeClickable(firstAccount)).click();
    }

    public void clickAccount(String accountNumber){

        wait.until(ExpectedConditions.elementToBeClickable(firstAccount));

        for (WebElement link : accountLinks) {
            if (link.getText().equals(accountNumber)) {
                link.click();
                return;
            }
        }
        throw new AssertionError("Account not found: " + accountNumber);
    }

    public List<String> getAccountData(String accountId) {

        for (List<String> row : getTableData()) {
            if (row.get(0).trim().equals(accountId)) {
                return row;
            }
        }

        throw new AssertionError("Account not found: " + accountId);
    }

 //   public void clickFirstAccount(){
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("#accountTable tbody td a"))).click();
//    }

//    public void clickAccount(String accountNumber){
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.linkText(accountNumber))).click();
//    }
}


