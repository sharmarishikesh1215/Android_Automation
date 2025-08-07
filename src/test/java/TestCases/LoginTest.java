package TestCases;

import Pages.LoginPage;
import TestCases.Base.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginTest;

    @BeforeMethod(description = "This is the login test cases")
    public void RegistrationSetupTest() {
        super.setUp();
        loginTest = new LoginPage(driver);
    }

    @Test(description = "Verify the login ")
    public void VerifyLogin() throws Exception {
        loginTest.Loginapp();
    }
}