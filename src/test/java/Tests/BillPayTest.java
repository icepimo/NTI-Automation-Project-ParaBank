
package Tests;

import Pages.SignInPage;
import Pages.BillPayPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BillPayTest extends BaseTest {

    @Test
    public void BillPayWithValidData() {

        SignInPage signIn = new SignInPage(driver, wait);

        signIn.customerLogin("mmmmmm", "123456");

        driver.get("https://parabank.parasoft.com/parabank/billpay.htm");

        BillPayPage billPay = new BillPayPage(driver, wait);

        billPay.PayBill(
                "Ahmed",
                "6 October",
                "Giza",
                "Giza",
                "12511",
                "101234567891",
                "123456",
                "123456",
                "50"
        );

        Assert.assertTrue(
                driver.getPageSource().contains("Bill Payment Complete"),
                "Bill payment was not completed successfully"
        );
    }
}
