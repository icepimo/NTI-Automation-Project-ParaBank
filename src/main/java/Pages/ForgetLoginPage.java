package Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
public class ForgetLoginPage extends BasePage {
    public ForgetLoginPage(WebDriver driver, WebDriverWait wait)
        { super(driver, wait);}
    @FindBy (xpath = "//a[normalize-space()='Forgot login info?']")
    WebElement forgetbt;


    @FindBy(xpath = "//input[@id='firstName']")
    WebElement FirstName;
    @FindBy(xpath = "//input[@id='lastName']")
    WebElement LastName;
    @FindBy(xpath = "//input[@id='address.street']")
    WebElement address;
    @FindBy(xpath = "//input[@id='address.city']")
    WebElement city;
    @FindBy(xpath = "//input[@id='address.state']")
    WebElement state;
    @FindBy(xpath = "//input[@id='address.zipCode']")
    WebElement zip;
    @FindBy(xpath = "//input[@id='ssn']")
    WebElement ssn;

    @FindBy(xpath = "//input[@value='Find My Login Info']")
    WebElement findmyloginbutton;
    public void Forget (){
        forgetbt.click();
    }
    public void Dataforgetlogin (String FN ,String LN ,String ad,String CY , String ST,int z ,int sn ){
        FirstName.sendKeys(FN);
        LastName.sendKeys(LN);
        address.sendKeys(ad);
        city.sendKeys(CY);
        state.sendKeys(ST);
        zip.sendKeys(""+z);
        ssn.sendKeys(""+sn);
        findmyloginbutton.click();
    }

}
