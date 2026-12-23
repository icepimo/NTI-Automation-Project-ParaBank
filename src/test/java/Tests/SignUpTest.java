package Tests;

import Pages.SignUpPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest{


    @Test
    public void validsignup() throws InterruptedException {


        SignUpPage sp =new SignUpPage(driver,wait);
        sp.register("m","mo","aa","ama","aa",1323,012345,123133,"msasdasdado","123456","123456");
         Thread.sleep(1000);
       Assert.assertEquals(sp.SignUpSuccessAssert(),"Your account was created successfully. You are now logged in.","ERROR");

    }

}
