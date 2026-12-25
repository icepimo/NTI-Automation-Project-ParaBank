package Pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loanpage extends BasePage {

    private final WebDriverWait wait;

    public Loanpage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath = "//a[normalize-space()='Request Loan']")
   private WebElement requestloan;

    @FindBy(id = "amount")
   private WebElement LoanAmount;

    @FindBy(id = "downPayment")
  private   WebElement Downpayment;

    @FindBy(xpath = "//select[@id='fromAccountId']")
  private   WebElement Fromaccount_dropdown;

    @FindBy(xpath = "//input[@value='Apply Now']")
  private   WebElement Applybutton;

    @FindBy(xpath = "//a[@id='newAccountId']")
    private WebElement newaccount;

    @FindBy(xpath = "//h1[normalize-space()='Account Details']")
    private WebElement detailsTitle;

    @FindBy(id = "accountId")
    private WebElement accountId;

    public void loanbt() {
        wait.until(ExpectedConditions.elementToBeClickable(requestloan)).click();
    }

    public void loandeail(String amount, String down) {
        wait.until(ExpectedConditions.visibilityOf(LoanAmount)).sendKeys(amount);
        Downpayment.sendKeys(down);

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#fromAccountId option"), 0));
        new Select(Fromaccount_dropdown).selectByIndex(0);

        Applybutton.click();
    }

    public String newaccount (){
        wait.until(ExpectedConditions.visibilityOf(newaccount));
        String number = newaccount.getText();
        newaccount.click();
        return number;
    }
    public boolean isAccountOpened(String number) {
        return wait.until(ExpectedConditions.textToBe(By.id("accountId"), number));
    }

    public String getDetailsTitle() {
        return wait.until(ExpectedConditions.visibilityOf(detailsTitle)).getText();
    }

    public String getAccountId(String number) {
        wait.until(ExpectedConditions.textToBePresentInElement(accountId, number));
        return accountId.getText();
    }
}