package Tests;

import Pages.SignInPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SignInTest extends BaseTest {

    @DataProvider(name = "providerInvalid")
    public Object[][] provider() {
        return new Object[][]{
                {"Ahmed1" , "123456"},
                {"Ahmed" , "1234567"},
                {"Ahmed3" , "12345678"},
                {"شسيبلا","شسيبل"},
                {"Ahmed@","123456"},
                {"Ahmed@" , "     "},
        };
    }
    @DataProvider(name = "providerEmpty")
    public Object[][] providerEmpty() {
        return new Object[][]{
                {"",""},
                {"   ","   "},
        };
    }

        @Test(dataProvider = "providerInvalid")
public void SignInCasesInvalid(String username, String password) {
            SignInPage signinPage = new SignInPage(driver);
            signinPage.customerLogin(username, password);
            Assert.assertEquals(signinPage.validationMessage(), "An internal error has occurred and has been logged." , "Not matched");
        }

    @Test(dataProvider = "providerEmpty")
    public void SignInCasesInvalidBlank(String username, String password) {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin(username, password);
        Assert.assertEquals(signinPage.emptyMessage(), "Please enter a username and password." , "Not matched");
    }

    @Test
    public void SignInCasesValid() {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin("Ahmed12", "Ahmed12");
        Assert.assertEquals(driver.getCurrentUrl(), "https://parabank.parasoft.com/parabank/overview.htm" , "Not matched");
    }
}
