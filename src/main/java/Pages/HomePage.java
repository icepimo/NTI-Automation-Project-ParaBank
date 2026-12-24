package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends  BasePage {

    @FindBy(className = "smallText")
            private WebElement Full_welcome_message;

    @FindBy(xpath = "//h1[@class='title']")
            private WebElement First_name_welcome_message;

    @FindBy(linkText = "Open New Account")
            private WebElement Open_account_link;

    @FindBy(linkText = "Accounts Overview")
            private WebElement Overview_link;

    @FindBy(linkText = "Transfer Funds")
            private WebElement Transfer_link;

    @FindBy(linkText = "Bill Pay")
            private WebElement Bill_pay_link;

    @FindBy(linkText = "Find Transactions")
            private WebElement Find_trans_link;

    @FindBy(linkText = "Update Contact Info")
            private WebElement Update_profile_link;

    @FindBy(linkText = "Request Loan")
            private WebElement Request_loan_link;

    @FindBy(linkText = "Log Out")
            private WebElement Logout_link;

   public HomePage(WebDriver driver){
        super(driver);
    }

    public  String getFullWelcomeMessage(){
       return Full_welcome_message.getText();
    }

    public  String getFirstNameWelcomeMessage(){
        return First_name_welcome_message.getText();
    }

    public  void   clickOpenAccountLink(){
        Open_account_link.click();
    }

    public  void   clickOverviewLink(){
        Overview_link.click();
    }

    public  void   clickTransferLink(){
        Transfer_link.click();
    }

    public  void   clickBill_payLink(){
        Bill_pay_link.click();
    }

    public  void   clickFind_transLink(){
        Find_trans_link.click();
    }

    public  void   clickUpdateProfileLink(){
        Update_profile_link.click();
    }

    public  void   clickRequestLoanLink(){
        Request_loan_link.click();
    }

    public  void   clickLogoutLink(){
        Logout_link.click();
    }


}
