package Tests;

import Pages.FindTransactionsPage;
import Pages.HomePage;
import Pages.SignInPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FindTransactionTest extends BaseTest{

    @DataProvider(name = "providerIDValid")
    public Object[][] providerIDValid(){
        return new Object[][]{
                {0 , "14232"}
        };
    }

    @DataProvider(name = "providerIDEmpty")
    public Object[][] providerIDEmpty(){
        return new Object[][]{
                {,}
        };
    }

    @DataProvider(name = "providerIDInvalid")
    public Object[][] providerIDInvalid(){
        return new Object[][]{
                {1 , "-14232"},
                {0 , "1234"},
                {1, "cvb"}
        };
    }

    @Test(dataProvider = "providerIDInvalid")
    public void FindIDInvalid(int index , String ID) {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin("Ahmed12" , "Ahmed12");
        HomePage homePage = new HomePage(driver);
        homePage.clickFind_transLink();
        FindTransactionsPage findTransactionsPage = new FindTransactionsPage(driver);
        findTransactionsPage.transactionId(ID , index);
        Assert.assertEquals(findTransactionsPage.transactionIdError() , "Invalid transaction ID"  ,"Not matched");
    }

    @Test(dataProvider = "providerIDEmpty")
    public void FindIDEmpty(){
        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("Ahmed12" , "Ahmed12");
        HomePage homePage = new HomePage(driver);
        homePage.clickFind_transLink();
        FindTransactionsPage findTransactionsPage = new FindTransactionsPage(driver);
        findTransactionsPage.IdClick();
        Assert.assertEquals(findTransactionsPage.transactionIdError() , "Invalid transaction ID" ,"Not matched");
    }

    @Test(dataProvider = "providerIDValid")
    public void FindIDValid(int index , String ID){
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin("Ahmed12" , "Ahmed12");
        HomePage homePage = new HomePage(driver);
        homePage.clickFind_transLink();
        FindTransactionsPage findTransactionsPage = new FindTransactionsPage(driver);
        findTransactionsPage.transactionId(ID , index);
    }
}
