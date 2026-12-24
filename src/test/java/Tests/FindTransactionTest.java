package Tests;

import Pages.FindTransactionsPage;
import Pages.HomePage;
import Pages.SignInPage;
import Pages.SignUpPage;
import org.testng.annotations.Test;

public class FindTransactionTest extends BaseTest{
    @Test
    public void TestFindTransaction(){
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin("Ahmed" , "12345");
        HomePage homePage = new HomePage(driver);
        homePage.clickFind_transLink();
        FindTransactionsPage findTransactionsPage = new FindTransactionsPage(driver);
        findTransactionsPage.transactionAmount(100 , 1);
    }
}
