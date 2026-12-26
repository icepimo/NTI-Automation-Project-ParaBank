package Tests;

import Pages.ForgetLoginPage;
import Pages.SignUpPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;;

public class ForgetLoginTest extends BaseTest {
@Test
    public void validforget ()throws InterruptedException{
    ForgetLoginPage FLT = new ForgetLoginPage(driver);
    FLT.Forget();
    FLT.Dataforgetlogin("ziad","elsayed","cairo","cairo","cairo",10,20);
    Thread.sleep(3000);
    Assert.assertEquals(driver.findElement(By.xpath("//*[@id=\"rightPanel\"]/h1")).getText().trim(),"Error!","false");
}
}
