package Tests;

import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class AccountDetailsTest extends BaseTest{

    @Test
    public void VerifyAccountDetails(){

        String accountType="CHECKING";

        SignInPage signInPage =new SignInPage(driver);
        signInPage.customerLogin("msasdasdado","123456");

        HomePage homePage =new HomePage(driver);
        homePage.clickOverviewLink();

        AccountsOverviewPage accountsOverviewPage =new AccountsOverviewPage(driver);
        accountsOverviewPage.clickFirstAccount();

        AccountDetailsPage accountDetailsPage =new AccountDetailsPage(driver);
        Assert.assertEquals(accountDetailsPage.GetTitle(),"Account Details");
        Assert.assertEquals(accountDetailsPage.GetAccountType(),accountType);
    }

    @Test
    public void VerifyNewAccountHasZeroTransactionRows() {

        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("msasdasdado", "123456");

        HomePage homePage = new HomePage(driver);
        homePage.clickOpenAccountLink();

        OpenNewAccountPage openNewAccountPage = new OpenNewAccountPage(driver);
        openNewAccountPage.open_new_account(1,1);

        AccountDetailsPage detailsPage = new AccountDetailsPage(driver);

        List<List<String>> transactions = detailsPage.getTableData();

        Assert.assertEquals(transactions.size(), 0);
        Assert.assertEquals(detailsPage.GetNoTransactions(), "No transactions found.");
    }

    @Test
    public void VerifyJanuaryFilterReturnsNoTransactions() {

        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("msasdasdado", "123456");

        HomePage homePage = new HomePage(driver);
        homePage.clickOpenAccountLink();

        OpenNewAccountPage openNewAccountPage = new OpenNewAccountPage(driver);
        openNewAccountPage.open_new_account(1,1);

        AccountDetailsPage detailsPage = new AccountDetailsPage(driver);

        detailsPage.GetMonth("January");
        detailsPage.clickSubmitButton();

        Assert.assertEquals(detailsPage.GetNoTransactions(), "No transactions found.");
        Assert.assertEquals(detailsPage.getTableData().size(), 0);
    }

    @Test
    public void VerifyCreditFilterReturnsNoTransactions() {

        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("kareem2", "kemo1243");

        HomePage homePage = new HomePage(driver);
        homePage.clickOpenAccountLink();

        OpenNewAccountPage openNewAccountPage = new OpenNewAccountPage(driver);
        openNewAccountPage.open_new_account(1,1);

        AccountDetailsPage detailsPage = new AccountDetailsPage(driver);

        Assert.assertEquals(detailsPage.GetTitle(), "Account Details");

        Assert.assertEquals(detailsPage.getTableData().size(), 0);
    }

    @Test
    public void VerifyTransactionDate() {

        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("msasdasdado", "123456");

        HomePage homePage = new HomePage(driver);
        homePage.clickOverviewLink();


        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);
        overviewPage.clickFirstAccount();

        AccountDetailsPage detailsPage = new AccountDetailsPage(driver);

        detailsPage.GetTransactionType("Debit");
        detailsPage.clickSubmitButton();
        List<List<String>> transactions = detailsPage.getTableData();


        Assert.assertTrue(transactions.size() > 0, "No transactions available");

        List<String> transaction = transactions.get(0);

        Assert.assertEquals(transaction.get(0), "12-26-2026");
    }

    @Test
    public void VerifyCreditAmount() {

        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("msasdasdado", "123456");

        HomePage homePage = new HomePage(driver);
        homePage.clickOverviewLink();

        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);
        overviewPage.clickFirstAccount();

        AccountDetailsPage detailsPage = new AccountDetailsPage(driver);


        detailsPage.GetTransactionType("Debit");
        detailsPage.clickSubmitButton();
        List<List<String>> transactions = detailsPage.getTableData();



        List<String> account = transactions.get(0);

        Assert.assertEquals(account.get(3), "");
    }

    @Test
    public void VerifyDebitAmount() {

        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("msasdasdado", "123456");

        HomePage homePage = new HomePage(driver);
        homePage.clickOverviewLink();

        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);
        overviewPage.clickFirstAccount();

        AccountDetailsPage detailsPage = new AccountDetailsPage(driver);

        detailsPage.GetTransactionType("Debit");
        detailsPage.clickSubmitButton();
        List<List<String>> transactions = detailsPage.getTableData();


        Assert.assertTrue(transactions.size() > 1, "No transactions available");

        List<String> account = transactions.get(0);

        Assert.assertEquals(account.get(2), "$100.00");
    }
}
