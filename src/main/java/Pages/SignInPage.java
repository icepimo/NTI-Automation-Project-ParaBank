package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignInPage extends BasePage {

    // Var initiation and putting the relative path
    @FindBy (xpath = "//input[@name='username']")
    private WebElement userName;
    @FindBy (xpath = "//input[@name='password']")
    private WebElement password;
    @FindBy (xpath = "//input[@value='Log In']")
    private WebElement signInButton;

    // The constructor that extends this var from the BasePage
    public SignInPage(WebDriver driver , WebDriverWait wait) {
        super(driver, wait);
    }
    // The customer login to get this data for the signin and click to get to the home page
    public void customerLogin(String username, String pass) {
        userName.sendKeys(username);
        password.sendKeys(pass);
        signInButton.click();

    }

}
