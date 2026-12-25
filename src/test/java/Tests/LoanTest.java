package Tests;

import Pages.Loanpage;
import Pages.SignInPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoanTest extends BaseTest {

    @Test
    public void requestLoan() {
        SignInPage s = new SignInPage(driver);
        s.customerLogin("ziaddd", "123456");

        Loanpage loan = new Loanpage(driver);
        loan.loanbt();
        loan.loandeail("10", "5");

        String number = loan.newaccount();
        Assert.assertEquals(loan.getDetailsTitle(), "Account Details", "Error");
        Assert.assertEquals(loan.getAccountId(number), number, "Wrong account");
    }
}
