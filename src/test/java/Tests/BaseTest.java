package Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileWriter;

import java.time.Duration;

public class BaseTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeSuite
    public void setupAllureEnvironment() {
        createAllureEnvironment();
    }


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

    public void Stop(ITestResult result){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String testCaseName=result.getMethod().getMethodName();
        File destFile=new File("target"+File.separator+"screenshots"+File.separator+testCaseName+".png");
        if (!result.isSuccess()) {
            takeScreenshot(destFile);
        }
        driver.quit();
    }

    public void takeScreenshot(File destFile){
        File file= ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(file,destFile);
            InputStream is=new FileInputStream(destFile);
            Allure.addAttachment("screenshot",is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void createAllureEnvironment() {
        String browser = System.getProperty("browser", "Chrome");

        File allureResultsDirectory = new File("allure-results");

        if (!allureResultsDirectory.exists()) {
            allureResultsDirectory.mkdirs();
        }

        File environmentFile =
                new File(allureResultsDirectory, "environment.properties");

        try (FileWriter writer = new FileWriter(environmentFile)) {

            writer.write("Browser=" + browser + System.lineSeparator());
            writer.write("Operating System=" + System.getProperty("os.name")
                    + System.lineSeparator());
            writer.write("Java Version=" + System.getProperty("java.version")
                    + System.lineSeparator());
            writer.write("Environment=QA" + System.lineSeparator());
            writer.write("Application=paraBank" + System.lineSeparator());

        } catch (IOException e) {
            throw new RuntimeException("Could not create Allure environment file", e);
        }
    }
}
