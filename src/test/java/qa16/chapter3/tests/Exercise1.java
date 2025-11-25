package qa16.chapter3.tests;

import org.testng.annotations.Test;
import qa16.chapter3.pages.LoginPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class Exercise1 {
    @Test
    public void loginRefactored() {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
        loginPage.login("george.datcu@hotmail.com", "qazXSW@13");

        // Verificare simplă inline sau prin HomePage
        $(".main_column").shouldBe(visible);
    }
}
