package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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





  public   AccountsOverviewPage(WebDriver driver, WebDriverWait wait){
        super(driver);
    }

    public void Columns_size(){
        System.out.println(accountsOverviewColumns.size());
    }
    public void ROWS_size(){
        System.out.println(accountsOverviewRows.size());
    }

    public void Print_the_headers_of_the_table(){
        for (WebElement columns : accountsOverviewColumns) {
            System.out.println(columns.getText());
        }
    }

    public void Print_the_rows_of_the_table(){
        for (WebElement rows : accountsOverviewRows) {
            for (WebElement cell : rows.findElements(By.tagName("td"))) {
                System.out.println(cell.getText());
            }
            System.out.println("-----");
        }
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

 //   public void clickFirstAccount(){
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.cssSelector("#accountTable tbody td a"))).click();
//    }

//    public void clickAccount(String accountNumber){
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.linkText(accountNumber))).click();
//    }
}


