
package Tests;

import Pages.SignInPage;
import Pages.BillPayPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BillPayTest extends BaseTest {

    public void Login() {

        SignInPage signIn = new SignInPage(driver);
        signIn.customerLogin("mmmmmm", "123456");

        driver.get("https://parabank.parasoft.com/parabank/billpay.htm");
    }

    @Test
    public void ValidPayment() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "50");

        Assert.assertEquals(
                billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    @Test
    public void DecimalAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "25.50");

        Assert.assertEquals(
                billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    @Test
    public void SmallAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "1");

        Assert.assertEquals(
                billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    @Test
    public void LargeAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "100");

        Assert.assertEquals(
                billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    @Test
    public void DifferentPayee() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Mohamed", "Cairo Street", "Cairo",
                "Cairo", "11511", "01112345678",
                "654321", "654321", "30");

        Assert.assertEquals(
                billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    @Test
    public void VerifyPayeeName() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "50");

        Assert.assertTrue(
                driver.getPageSource().contains("Ahmed"));
    }

    @Test
    public void VerifyPaymentAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "75");

        Assert.assertTrue(
                driver.getPageSource().contains("75"));
    }

    @Test
    public void VerifyConfirmationPage() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "40");

        Assert.assertTrue(
                driver.getPageSource().contains("Bill Payment Complete"));
    }

    @Test
    public void EmptyPayeeName() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "50");

        Assert.assertFalse(
                driver.getPageSource().contains("Bill Payment Complete"));
    }

    @Test
    public void MismatchedAccountNumbers() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "999999", "50");

        Assert.assertFalse(
                driver.getPageSource().contains("Bill Payment Complete"));
    }
}
