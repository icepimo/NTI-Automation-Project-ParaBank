package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenNewAccountPage extends BasePage {


    public OpenNewAccountPage(WebDriver driver) {
        super(driver);


    }


    @FindBy(xpath = "//a[normalize-space()='Open New Account']")
    private WebElement NewAccBtn;

    public void   clickNewAccBtn() {
        NewAccBtn.click();
    }

    @FindBy(xpath = "//*[@id=\"type\"]")
    private WebElement Acctype_Dropdown;

    @FindBy(id = "fromAccountId")
    private WebElement accnumber_Dropdown;

    @FindBy(xpath = "//*[@id=\"openAccountForm\"]/form/div/input")
    private WebElement Create_Btn;

    @FindBy(xpath = "//*[@id=\"newAccountId\"]")
    private WebElement AccId;
    @FindBy(xpath = "//td[@id='accountId']")
    private WebElement AccId2;
    @FindBy(xpath = "//h1[normalize-space()='Account Details']")
    private WebElement DetailsAssert;

    public void   open_new_account(int acctypeindex,int transferaccindex)  {

        Select s =new Select(Acctype_Dropdown);
        s.selectByIndex(acctypeindex);
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#fromAccountId option"), 0));
       Select s1 = new Select(accnumber_Dropdown);
       s1.selectByIndex(transferaccindex);
        Create_Btn.click();
        wait.until(ExpectedConditions.visibilityOf(AccId));

        AccId.click();
        wait.until(ExpectedConditions.visibilityOf(AccId2));



    }

    public String Get_Id()  {

        wait.until(ExpectedConditions.visibilityOf(AccId2));
        wait.until(driver -> !AccId2.getText().trim().isEmpty());
        return AccId2.getText().trim();
    }

    public String DetailsAssert(){
        wait.until(ExpectedConditions.visibilityOf(DetailsAssert));
        return DetailsAssert.getText() ;
    }





}
