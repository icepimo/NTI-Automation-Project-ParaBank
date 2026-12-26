
package Tests;

import Pages.SignInPage;
import Pages.UpdateProfilePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateProfileTest extends BaseTest {

    private void Login() {

        SignInPage signIn = new SignInPage(driver);
        signIn.customerLogin("mmmmmm", "123456");

        driver.get("https://parabank.parasoft.com/parabank/updateprofile.htm");
    }

    private UpdateProfilePage openUpdateProfile() {
        Login();
        return new UpdateProfilePage(driver);
    }

    private void checkSuccess() {
        Assert.assertTrue(
                driver.getPageSource().contains(
                        "Your updated address and phone number have been added to the system."),
                "Profile update confirmation was not displayed"
        );
    }

    // TC01: Update all profile fields
    @Test
    public void UpdateAllProfileFields() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Ahmed", "Hassan", "6 October",
                "Giza", "Giza", "12511", "01012345678");

        checkSuccess();
    }

    // TC02: Update First Name only
    @Test
    public void UpdateFirstName() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Mohamed", "Hassan", "6 October",
                "Giza", "Giza", "12511", "01012345678");

        Assert.assertEquals(profile.getFirstName(), "Mohamed");
    }

    // TC03: Update Last Name only
    @Test
    public void UpdateLastName() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Ahmed", "Mohamed", "6 October",
                "Giza", "Giza", "12511", "01012345678");

        Assert.assertEquals(profile.getLastName(), "Mohamed");
    }

    // TC04: Update Address only
    @Test
    public void UpdateAddress() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Ahmed", "Hassan", "New Cairo",
                "Giza", "Giza", "12511", "01012345678");

        Assert.assertEquals(profile.getAddress(), "New Cairo");
    }

    // TC05: Update City only
    @Test
    public void UpdateCity() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Ahmed", "Hassan", "6 October",
                "Cairo", "Giza", "12511", "01012345678");

        Assert.assertEquals(profile.getCity(), "Cairo");
    }

    // TC06: Update State only
    @Test
    public void UpdateState() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Ahmed", "Hassan", "6 October",
                "Giza", "Cairo", "12511", "01012345678");

        Assert.assertEquals(profile.getState(), "Cairo");
    }

    // TC07: Update Zip Code only
    @Test
    public void UpdateZipCode() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Ahmed", "Hassan", "6 October",
                "Giza", "Giza", "11511", "01012345678");

        Assert.assertEquals(profile.getZipCode(), "11511");
    }

    // TC08: Update Phone Number only
    @Test
    public void UpdatePhoneNumber() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Ahmed", "Hassan", "6 October",
                "Giza", "Giza", "12511", "01112345678");

        Assert.assertEquals(profile.getPhoneNumber(), "01112345678");
    }

    // TC09: Submit profile with empty First Name
    @Test
    public void EmptyFirstName() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("", "Hassan", "6 October",
                "Giza", "Giza", "12511", "01012345678");

        System.out.println(
                driver.findElement(org.openqa.selenium.By.tagName("body")).getText()
        );

        // Check the actual website behavior before deciding the final assertion.
    }

    // TC10: Verify profile data after refreshing the page
    @Test
    public void VerifyProfileDataAfterRefresh() {

        UpdateProfilePage profile = openUpdateProfile();

        profile.UpdateProfile("Mohamed", "Hassan", "6 October",
                "Giza", "Giza", "12511", "01012345678");

        checkSuccess();

        driver.navigate().refresh();

        Assert.assertEquals(profile.getFirstName(), "Mohamed");
        Assert.assertEquals(profile.getLastName(), "Hassan");
        Assert.assertEquals(profile.getAddress(), "6 October");
        Assert.assertEquals(profile.getCity(), "Giza");
        Assert.assertEquals(profile.getState(), "Giza");
        Assert.assertEquals(profile.getZipCode(), "12511");
        Assert.assertEquals(profile.getPhoneNumber(), "01012345678");
    }
}
