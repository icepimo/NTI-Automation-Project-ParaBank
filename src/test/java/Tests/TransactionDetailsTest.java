package Tests;

import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransactionDetailsTest extends BaseTest {

    @Test
    public void VerifyTransactionDetails() {

        SignInPage signInPage = new SignInPage(driver);
        signInPage.customerLogin("msasdasdado", "123456");

        HomePage homePage = new HomePage(driver);
        homePage.clickOverviewLink();

        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);
        overviewPage.clickFirstAccount();

        AccountDetailsPage accountDetailsPage = new AccountDetailsPage(driver);
        accountDetailsPage.clickFundsTransferSent(1);

        TransactionDetailsPage transactionDetailsPage = new TransactionDetailsPage(driver);

        Assert.assertFalse(transactionDetailsPage.getTransactionID().trim().isEmpty(),"Transaction ID is empty");

        Assert.assertFalse(transactionDetailsPage.getTransactionDate().trim().isEmpty(),"Transaction Date is empty");

        Assert.assertFalse(transactionDetailsPage.getTransactionDescription().trim().isEmpty(),"Transaction Description is empty");

        Assert.assertFalse(transactionDetailsPage.getTransactionType().trim().isEmpty(),"Transaction Type is empty");

        Assert.assertFalse(transactionDetailsPage.getTransactionAmount().trim().isEmpty(),"Transaction Amount is empty");
    }
}