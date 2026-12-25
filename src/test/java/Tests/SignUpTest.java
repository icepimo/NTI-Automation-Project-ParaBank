package Tests;


import Pages.*;
import Pages.SignUpPage;
import org.openqa.selenium.support.FindBy;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest{
    @Test
    public void Valid_signup() {
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"momantawy","123456","123456");
       Assert.assertEquals(sp.SignUpSuccessAssert(),"Your account was created successfully. You are now logged in.","ERROR");
    }

   @Test
    public void Empty_all_data()   {
        SignUpPage sp =new SignUpPage(driver);
        sp.EmptySignUp();
        Assert.assertEquals(driver.getCurrentUrl(),"https://parabank.parasoft.com/parabank/register.htm","ERROR");
   }


   @Test
    public void Empty_First_Name(){

        SignUpPage sp =new SignUpPage(driver);
        sp.register("","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"mo15","123456","123456");
         Assert.assertEquals(sp.FnameAsser(),"First name is required.","ERROR");
   }

    @Test
    public void Empty_Last_Name(){
        SignUpPage sp =new SignUpPage(driver);
       sp.register("Mo","","cairo","cairo","cairo",1323,0123451151,1231,"mo10","123456","123456");
       Assert.assertEquals(sp.LnameAsser(),"Last name is required.","ERROR");
   }
    @Test
    public void  Empty_Address(){
        SignUpPage sp =new SignUpPage(driver);
       sp.register("Mo","mantawy","","cairo","cairo",1323,0123451151,1231,"m32","123456","123456");
      Assert.assertEquals(sp.AddressAsser(),"Address is required.","ERROR");
   }
    @Test
    public void Empty_City(){
        SignUpPage sp =new SignUpPage(driver);
       sp.register("mohamed","mantawy","cairo","","cairo",1323,0123451151,1231,"m11","123456","123456");
       Assert.assertEquals(sp.CityAsser(),"City is required.","ERROR");
   }
    @Test
    public void Empty_State(){
        SignUpPage sp =new SignUpPage(driver);
       sp.register("mohamed","mantawy","cairo","cairo","",1323,0123451151,1231,"mant10","123456","123456");
        Assert.assertEquals(sp.StateAsser(),"State is required.","ERROR");
    }
    @Test
    public void not_matched_password(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"anwy","123456","12345");
        Assert.assertEquals(sp.matchedpassworderror(),"Passwords did not match.","ERROR");
    }

    @DataProvider (name = "validusers")
    public Object[][] valid_users(){


        SignUpPage sp =new SignUpPage(driver);
        sp.register("m","mo","aa","ama","aa",1323,012345,123133,"msasdasdado","123456","123456");
         Thread.sleep(1000);
       Assert.assertEquals(sp.SignUpSuccessAssert(),"Your account was created successfully. You are now logged in.","ERROR");

        return new Object[][]{

                {"ahmed","khaled","cairo","cairo","cairo",1113,12333,150000,"ahmed","123","123"},
                {"jo","amr","cairo","cairo","cairo",1113,12333,150000,"ahmed","123","123"},
                {"leo","messi","barca","barca","barca",10,10,10,"ahmed","123","123"}

        } ;
    }

        @Test(dataProvider = "validusers")
        public void Valid_users(String fn, String ln, String Address, String city, String state, int zip,
                                int phone, int ssn, String username, String password, String repeated){

         SignUpPage sp =new SignUpPage(driver);
         sp.register(fn, ln, Address, city, state, zip,
             phone, ssn, username, password, repeated);
        }

   @Test
    public void Special_Characters_inFNA(){
        SignUpPage sp =new SignUpPage(driver);
       sp.register("mohamed@@","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"mo00","123456","123456");

   }    //bug Fna by2bl special Character

    @Test
    public void Special_Characters_inLNA(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"mo100000","123456","123456");

    }   //bug Lna by2bl special Character

    @Test
    public void Arabic_Username()  {       // bug by2oly n l user name already exist w hwo asln gded w b y create random username of special character ($%$#^##%$&&$&$&^)

        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"محمداحمد","123456","123456");

    }

    @Test  //bug system by accept l space 3ady bs
    public void Only_Space_in_All_Fields() {
        SignUpPage sp =new SignUpPage(driver);
        sp.register(" "," ","  ", "  ", " ", " ", " ", " ", "                                                                                                                         ", "   ","   ");
    }

    @Test   //bug system by2bl l  space only in password
     public void OnlySpace_Password(){
         SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"lkldkcjlsd","    ","    ");

    }

    @Test //bug system by2bl very weak password
    public void WeakPassword(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"gkkgjkkgjkjkh","1","1");

    }

    @Test
    public void Arabic_Password(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"gkkgjkkdsيسؤيسسيؤfdfsdgjkjkh","احمد","احمد");

    }




    @Test  //bug by2bl phone number so8aer mafrood yb2a fe range ll phone number
    public void smallphonenumber__Invalid(){

        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,010,1231,"sdadadadadasd","1","1");



    }


  @Test  //bug by2bl string f l phone
    public void Text_in_phonenumber(){
        SignUpPage sp =new SignUpPage(driver);
      sp.register("mo","aaa","aaa","aaa","saa","222","asmnnad","123","mskajdjalhjd","123","123");

    }


    @Test  //bug by2bl string f l phone
    public void Text_in_Ssn(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mo","aaa","aaa","aaa","saa","222","1000000","skshxks","mskassssssjdjalhjd","123","123");

    }

@Test
    public  void Already_existsUsername(){
    SignUpPage sp =new SignUpPage(driver);
    sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"momantawy","123456","123456");
    Assert.assertEquals(sp.AlreadyexixstsAssert(),"This username already exists.","Error");
}

    @Test
    public  void empty_confirmed_password(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"momantawy","123456","");
        Assert.assertEquals(sp.matchedpassworderror(),"Password confirmation is required.","Error");
    }



    @Test
    public  void bigUsername(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,0123451151,1231,"momassssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssntawy","123456","123456");
     }


     @Test  //bug by2bl negative phone number
    public void negativephone_number(){
        SignUpPage sp =new SignUpPage(driver);
         sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,-100,1231,"cristiano","123456","123456");

    }


    @Test
    public void negative_ssn(){
        SignUpPage sp =new SignUpPage(driver);
        sp.register("mohamed","mantawy","cairo","cairo","cairo",1323,01010,-1500,"pedri","123456","123456");


    }

}









