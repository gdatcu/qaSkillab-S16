package qa16.chapter3.tests;

import org.testng.annotations.Test;
import qa16.chapter3.pages.LoginPage;

public class HapifyLoginTestWithPom {

    @Test
    public void loginTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
        loginPage
                .login("george.datcu@hotmail.com", "qazXSW@13")
                .checkUserIsLoggedIn();
    }
}
