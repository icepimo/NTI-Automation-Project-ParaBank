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

    @FindBy(linkText = "openaccount.htm")
            private WebElement Open_account_link;

    @FindBy(linkText = "overview.htm")
            private WebElement Overview_link;

    @FindBy(linkText = "transfer.htm")
            private WebElement Transfer_link;

    @FindBy(linkText = "billpay.htm")
            private WebElement Bill_pay_link;

    @FindBy(linkText = "findtrans.htm")
            private WebElement Find_trans_link;

    @FindBy(linkText = "updateprofile.htm")
            private WebElement Update_profile_link;

    @FindBy(linkText = "requestloan.htm")
            private WebElement Request_loan_link;

    @FindBy(linkText = "logout.htm")
            private WebElement Logout_link;

    HomePage(WebDriver driver, WebDriverWait wait){
        super(driver,wait);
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
