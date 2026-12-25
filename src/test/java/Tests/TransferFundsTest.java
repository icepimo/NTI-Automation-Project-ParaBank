package Tests;

import Pages.HomePage;
import Pages.SignInPage;
import Pages.TransferFundsPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TransferFundsTest extends BaseTest {

    @DataProvider(name = "providerInvalid")
    public Object[][] provider() {
        return new Object[][]{
                {100, 0 ,0},
                {-100, 0 ,0},
                {1000000000 , 0 , 0},
                {Integer.parseInt("@"), 1 , 0},
                {Integer.parseInt("asdfg"), 1 , 1},
        };
    }
    @Test
    public void FundsValid(){
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin("Ahmed12" , "Ahmed12");
        HomePage homePage = new HomePage(driver);
        homePage.clickTransferLink();
    TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
    transferFundsPage.transferFunds(100 , 0 , 1);

    }

    @Test
    public void FundsEmpty(){
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin("Ahmed12" , "Ahmed12");
        HomePage homePage = new HomePage(driver);
        homePage.clickTransferLink();
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.transferFundsButtonClick();
        Assert.assertEquals(transferFundsPage.errorMessage(), "An internal error has occurred and has been logged." , "Not matched");
    }

    @Test(dataProvider = "providerInvalid")
    public void FundsInvalid(int amount,int index,int index1){
        SignInPage signinPage = new SignInPage(driver);
        signinPage.customerLogin("Ahmed12" , "Ahmed12");
        HomePage homePage = new HomePage(driver);
        homePage.clickTransferLink();
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.transferFunds(amount , index , index1);
        Assert.assertEquals(transferFundsPage.errorMessage(), "An internal error has occurred and has been logged." , "Not matched");
    }

}
