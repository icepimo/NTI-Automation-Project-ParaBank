package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpPage extends  BasePage{

    public SignUpPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

@FindBy(xpath = "//*[@id=\"loginPanel\"]/p[2]/a")
  private WebElement SignUpLink;
    @FindBy(xpath = "//input[@id='customer.firstName']")
  private   WebElement FN;
  @FindBy(xpath = "//input[@id='customer.lastName']")
 private WebElement LN;
  @FindBy(xpath = "//input[@id='customer.address.street']")
 private WebElement ADD;
  @FindBy(xpath = "//input[@id='customer.address.city']")
  private WebElement City;
  @FindBy(xpath = "//input[@id='customer.address.state']")
   private WebElement State;

  @FindBy(xpath = "//input[@id='customer.address.zipCode']")
 private WebElement Zip;

  @FindBy(xpath = "//input[@id='customer.phoneNumber']")
 private WebElement Phone;

  @FindBy(xpath = "//input[@id='customer.ssn']")
  private WebElement SSN;

  @FindBy(xpath = "//input[@id='customer.username']")
  private WebElement Username;
  @FindBy(xpath = "//input[@id='customer.password']")
 private WebElement Password;

  @FindBy(xpath = "//input[@id='repeatedPassword']")
  private WebElement RepeatedPassword;

@FindBy(xpath = "//input[@value='Register']")
private WebElement RegisterBtn;
@FindBy(xpath = "//*[@id=\"rightPanel\"]/p")
private WebElement Successmessage;

public  void register(String fn,String ln,String Address,String city,String state, int zip,
                      int phone,int ssn,String username,String password, String repeated)  {
    SignUpLink.click();
    FN.sendKeys(fn);
    LN.sendKeys(ln);
    ADD.sendKeys(Address);
    City.sendKeys(city);
    State.sendKeys(state);
    Zip.sendKeys(""+zip);
    Phone.sendKeys(""+phone);
    SSN.sendKeys(""+ssn);
    Username.sendKeys(username);
    Password.sendKeys(password);
    RepeatedPassword.sendKeys(repeated);
    RegisterBtn.click();



}

public String SignUpSuccessAssert()
{
   return Successmessage.getText();
}



}
