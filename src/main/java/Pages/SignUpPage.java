package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpPage extends  BasePage{

    public SignUpPage(WebDriver driver) {
        super(driver);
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

@FindBy(xpath = "//*[@id=\"customer.firstName.errors\"]")
private WebElement EmptyFirstNameAssert;

@FindBy(xpath = "//*[@id=\"customer.lastName.errors\"]")
private WebElement EmptyLastNameAssert;

@FindBy(xpath = "//*[@id=\"customer.address.street.errors\"]")
private WebElement EmptyAddressError;

@FindBy(xpath = "//*[@id=\"customer.address.city.errors\"]")
private WebElement EmptyCityError;

@FindBy(xpath = "//*[@id=\"customer.address.state.errors\"]")
private WebElement EmptyStateError;

@FindBy(xpath = "//*[@id=\"customer.address.zipCode.errors\"]")
WebElement EmptyZipCode;
@FindBy(xpath = "//*[@id=\"repeatedPassword.errors\"]")
private WebElement EmptyRepeatedPasswordError;


@FindBy (xpath = "//*[@id=\"customer.username.errors\"]")
private WebElement  ExixtsUsernameError;

@FindBy(xpath = "//*[@id=\"repeatedPassword.errors\"]")
private  WebElement  RepeatedPasswordError;
public  void register(String fn,String ln,String Address,String city,String state, int zip,
                      int phone,int ssn,String username,String password, String repeated)  {
    SignUpLink.click();
    FN.sendKeys(fn);
    LN.sendKeys(ln);
    ADD.sendKeys(Address);
    City.sendKeys(city);
    State.sendKeys(state);
    Zip.sendKeys(String.valueOf(zip));
    Phone.sendKeys(String.valueOf(phone));
    SSN.sendKeys(String.valueOf(ssn));
    Username.sendKeys(username);
    Password.sendKeys(password);
    RepeatedPassword.sendKeys(repeated);
    RegisterBtn.click();
}

    public void register(String fn, String ln, String Address, String city, String state, String zip,
                         String phone, String ssn, String username, String password, String repeated) {
        SignUpLink.click();
        FN.sendKeys(fn);
        LN.sendKeys(ln);
        ADD.sendKeys(Address);
        City.sendKeys(city);
        State.sendKeys(state);
        Zip.sendKeys(zip);
        Phone.sendKeys(phone);
        SSN.sendKeys(ssn);
        Username.sendKeys(username);
        Password.sendKeys(password);
        RepeatedPassword.sendKeys(repeated);
        RegisterBtn.click();
    }


public void EmptySignUp(){
    SignUpLink.click();
    RegisterBtn.click();
}

public String SignUpSuccessAssert()
{
   return Successmessage.getText();
}


    public String FnameAsser(){
       return EmptyFirstNameAssert.getText();
    }

    public String LnameAsser(){
    return EmptyLastNameAssert.getText();
    }

    public String AddressAsser(){
    return EmptyAddressError.getText();
    }
    public String CityAsser(){
        return EmptyCityError.getText();
    }

    public String StateAsser(){
        return EmptyStateError.getText();
    }


 public String matchedpassworderror(){

   return EmptyRepeatedPasswordError.getText();


 }

 public  String AlreadyexixstsAssert(){

   return ExixtsUsernameError.getText();

 }
 public  String RepeatedPasswordError(){

    return RepeatedPasswordError.getText();
 }


    }







