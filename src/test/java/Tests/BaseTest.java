package Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    WebDriver driver;
    WebDriverWait wait;
    @BeforeMethod
    public void Start(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--host-resolver-rules="
                + "MAP *.googlesyndication.com 127.0.0.1,"
                + "MAP *.doubleclick.net 127.0.0.1,"
                + "MAP *.googleadservices.com 127.0.0.1,"              // byhandl l ads
                + "MAP *.adtrafficquality.google 127.0.0.1");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

    }

    @AfterMethod

    public void Stop(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.quit();
    }
}
