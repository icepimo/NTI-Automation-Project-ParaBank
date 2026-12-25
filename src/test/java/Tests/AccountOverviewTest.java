package Tests;

import Pages.AccountsOverviewPage;
import Pages.HomePage;
import Pages.OpenNewAccountPage;
import Pages.SignInPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class AccountOverviewTest extends BaseTest{


    @Test(priority=1)
    public void AccountOverviewTest(){
        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOverviewLink();

        AccountsOverviewPage  accountsOverviewPage=new AccountsOverviewPage(driver);
        Assert.assertEquals(accountsOverviewPage.returnOverviewPageTitle(),"Accounts Overview");
    }

    @Test(priority=2)
    public void findTheNumberOfAccountsInTheTable(){
        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOverviewLink();

        AccountsOverviewPage  accountsOverviewPage=new AccountsOverviewPage(driver);
        Assert.assertEquals(accountsOverviewPage.Columns_size(),3);
        Assert.assertEquals(accountsOverviewPage.ROWS_size(),1);
    }

    @Test(priority = 3)
    public void findTheHeadersTitles(){
        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOverviewLink();

        AccountsOverviewPage  accountsOverviewPage=new AccountsOverviewPage(driver);
        Assert.assertEquals(accountsOverviewPage.Print_the_headers_of_the_table(),Arrays.asList("Account", "Balance*", "Available Amount"));
    }

    @Test(priority = 4)
    public void VerifyThatTheNewAccountIsAdded(){
        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOpenAccountLink();

        OpenNewAccountPage openNewAccountPage =new OpenNewAccountPage(driver);
        openNewAccountPage.open_new_account(1,1);


        homePage.clickOverviewLink();

        AccountsOverviewPage accountsOverviewPage=new AccountsOverviewPage(driver);
        Assert.assertEquals(accountsOverviewPage.ROWS_size(),2);
    }

    @Test(priority = 5)
    public void VerifyThatTheNewAccountIsUpdated()  {

        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOpenAccountLink();

        OpenNewAccountPage openNewAccountPage =new OpenNewAccountPage(driver);
        openNewAccountPage.open_new_account(1,1);
        String accountId= openNewAccountPage.Get_Id();

        homePage.clickOverviewLink();

        AccountsOverviewPage accountsOverviewPage=new AccountsOverviewPage(driver);
        List<String> account = accountsOverviewPage.getAccountData(accountId);
        Assert.assertEquals(account.get(0),accountId);
    }

    @Test(priority = 6)
    public void VerifyTheNewAccountBalance(){

        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOpenAccountLink();

        OpenNewAccountPage openNewAccountPage =new OpenNewAccountPage(driver);
        openNewAccountPage.open_new_account(1,1);
        String accountId= openNewAccountPage.Get_Id();


        homePage.clickOverviewLink();

        AccountsOverviewPage accountsOverviewPage=new AccountsOverviewPage(driver);
        List<String> account = accountsOverviewPage.getAccountData(accountId);
        Assert.assertEquals(account.get(1),"$100.00");
    }

    @Test(priority = 7)
    public void VerifyTheNewAccountAvailableAmount(){

        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOpenAccountLink();


        OpenNewAccountPage openNewAccountPage =new OpenNewAccountPage(driver);
        openNewAccountPage.open_new_account(1,1);
        String accountId= openNewAccountPage.Get_Id();


        homePage.clickOverviewLink();

        AccountsOverviewPage accountsOverviewPage=new AccountsOverviewPage(driver);
        List<String> account = accountsOverviewPage.getAccountData(accountId);
        Assert.assertEquals(account.get(2),"$100.00");
    }
}
