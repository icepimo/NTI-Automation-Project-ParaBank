package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransactionDetailsPage extends BasePage {

    @FindBy(xpath = "//*[@id=\"rightPanel\"]/table/tbody/tr[1]/td[2]")
        private WebElement transactionID;

    @FindBy(xpath = "//*[@id=\"rightPanel\"]/table/tbody/tr[2]/td[2]")
        private WebElement transactionDate;

    @FindBy(xpath = "//*[@id=\"rightPanel\"]/table/tbody/tr[3]/td[2]")
        private WebElement transactionDescription;

    @FindBy(xpath = "//*[@id=\"rightPanel\"]/table/tbody/tr[4]/td[2]")
        private WebElement transactionType;

    @FindBy(xpath = "//*[@id=\"rightPanel\"]/table/tbody/tr[5]/td[2]")
        private WebElement transactionAmount;

    public  TransactionDetailsPage(WebDriver driver, WebDriverWait wait) {
        super(driver);
    }

    public String getTransactionID(){
       return  transactionID.getText();
    }

    public String getTransactionDate(){
        return  transactionDate.getText();
    }

    public String getTransactionDescription(){
        return  transactionDescription.getText();
    }

    public String getTransactionType(){
        return  transactionType.getText();
    }

    public String getTransactionAmount(){
        return  transactionAmount.getText();
    }
}
