package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignInPage extends BasePage {

    @FindBy (xpath = "//input[@name='username']")
    private WebElement userName;
    @FindBy (xpath = "//input[@name='password']")
    private WebElement password;
    @FindBy (xpath = "//input[@value='Log In']")
    private WebElement signInButton;
    @FindBy (xpath = "//p[@class='error']")
    private WebElement signInTitle;
    @FindBy (xpath = "//*[@id=\"rightPanel\"]/p")
    private WebElement emptyMessage;

    public SignInPage(WebDriver driver) {
        super(driver);
    }

    public void customerLogin(String username, String pass) {
        userName.sendKeys(username);
        password.sendKeys(pass);
        signInButton.click();
    }

    public String validationMessage() {
        wait.until(ExpectedConditions.visibilityOf(signInTitle));
        return signInTitle.getText();
    }

    public String emptyMessage() {
        wait.until(ExpectedConditions.visibilityOf(emptyMessage));
        return emptyMessage.getText();
    }

}
