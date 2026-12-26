package Tests;

import Pages.HomePage;
import Pages.OpenNewAccountPage;
import Pages.SignInPage;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OpenNewAccountTest extends BaseTest{

 @BeforeMethod
 public void beforeMethod(){
  SignInPage s =new SignInPage(driver);
  s.customerLogin("momantawy1","123456");
  HomePage h =new HomePage(driver);
  h.clickOpenAccountLink();


 }
 @Test
 public void ValidNewSavingAccountTest()  {

     OpenNewAccountPage o = new OpenNewAccountPage(driver);
     o.open_new_account(1,0);
     Assert.assertEquals(o.DetailsAssert(),"Account Details","Error");
 }

 @Test
 public void ValidNewCheckingAccountTest()  {

  OpenNewAccountPage o = new OpenNewAccountPage(driver);
  o.open_new_account(0,0);
  Assert.assertEquals(o.DetailsAssert(),"Account Details","Error");
 }


 @DataProvider(name = "accounts")
 public Object[][] accounts(){

  return new Object[][]{
          {0,0},
          {1,1},
          {0,0}
  };
 }

@Test(dataProvider = "accounts")
 public void multipleAccountsforsameUserName(int index01, int index02) {
  OpenNewAccountPage o = new OpenNewAccountPage(driver);
  o.open_new_account(index01,index02);

}





}
