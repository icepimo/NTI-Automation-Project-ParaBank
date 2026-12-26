
package Tests;

import Pages.SignInPage;
import Pages.BillPayPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BillPayTest extends BaseTest {

    // Login Helper
    public void Login() {
        SignInPage signIn = new SignInPage(driver);
        signIn.customerLogin("mmmmmm", "123456");

        driver.get("https://parabank.parasoft.com/parabank/billpay.htm");
    }

    // TC01: Valid Payment
    @Test
    public void ValidPayment() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "50");

        System.out.println("Page Title: " + billPay.getConfirmationMessage());

        System.out.println(driver.findElement(
                org.openqa.selenium.By.tagName("body")).getText());

        Assert.assertEquals(
                billPay.getConfirmationMessage(),
                "Bill Payment Complete"
        );
    }

    // TC02: Decimal Amount
    @Test
    public void DecimalAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "25.50");

        Assert.assertEquals(billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    // TC03: Small Amount
    @Test
    public void SmallAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "1");

        Assert.assertEquals(billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    // TC04: Large Amount
    @Test
    public void LargeAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "100");

        Assert.assertEquals(billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    // TC05: Different Payee
    @Test
    public void DifferentPayee() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Mohamed", "Cairo Street", "Cairo",
                "Cairo", "11511", "01112345678",
                "654321", "654321", "30");

        Assert.assertEquals(billPay.getConfirmationMessage(),
                "Bill Payment Complete");
    }

    // TC06: Verify Payee Name
    @Test
    public void VerifyPayeeName() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "50");

        Assert.assertTrue(
                driver.getPageSource().contains("Ahmed"),
                "Payee name was not found in confirmation page"
        );
    }

    // TC07: Verify Payment Amount
    @Test
    public void VerifyPaymentAmount() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "75");

        Assert.assertTrue(
                driver.getPageSource().contains("75"),
                "Payment amount was not found in confirmation page"
        );
    }

    // TC08: Verify Confirmation Page
    @Test
    public void VerifyConfirmationPage() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "40");

        Assert.assertEquals(
                billPay.getConfirmationMessage(),
                "Bill Payment Complete"
        );
    }

    // TC09: Empty Payee Name
    @Test
    public void EmptyPayeeName() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "123456", "50");

        System.out.println(
                driver.findElement(
                        org.openqa.selenium.By.tagName("body")
                ).getText()
        );
    }

    // TC10: Mismatched Account Numbers
    @Test
    public void MismatchedAccountNumbers() {

        Login();

        BillPayPage billPay = new BillPayPage(driver);

        billPay.PayBill("Ahmed", "6 October", "Giza",
                "Giza", "12511", "01012345678",
                "123456", "999999", "50");

        System.out.println(
                driver.findElement(
                        org.openqa.selenium.By.tagName("body")
                ).getText()
        );
    }
}
