
package Tests;

import Pages.SignInPage;
import Pages.UpdateProfilePage;
import org.testng.annotations.Test;

public class UpdateProfileTest extends BaseTest {

    @Test
    public void UpdateProfileTest() throws InterruptedException {

        // Login
        SignInPage signIn = new SignInPage(driver, wait);

        signIn.customerLogin("mmmmmm", "123456");
        Thread.sleep(2000);

        // Navigate to Update Profile Page
        driver.get("https://parabank.parasoft.com/parabank/updateprofile.htm");
        Thread.sleep(2000);

        // Update Profile
        UpdateProfilePage updateProfile = new UpdateProfilePage(driver, wait);

        updateProfile.UpdateProfile(
                "Mohamed",
                "Hassan",
                "6 October",
                "Giza",
                "Giza",
                "12511",
                "01012345678"
        );
        Thread.sleep(2000);
    }
}
