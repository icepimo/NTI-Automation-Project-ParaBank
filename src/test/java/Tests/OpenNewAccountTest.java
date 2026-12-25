package Tests;

import Pages.OpenNewAccountPage;
import Pages.SignInPage;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenNewAccountTest extends BaseTest{

 @Test
    public void AddNew()  {
     SignInPage s =new SignInPage(driver);
     s.customerLogin("momantawy1","123456");
     OpenNewAccountPage o = new OpenNewAccountPage(driver);
     o.clickNewAccBtn();
     o.open_new_account();
     Assert.assertEquals(o.DetailsAssert(),"Account Details","Error");
 }
}
