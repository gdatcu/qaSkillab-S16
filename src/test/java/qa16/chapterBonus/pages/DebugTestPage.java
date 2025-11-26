package qa16.chapterBonus.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class DebugTestPage {

    // --- Selectori ---
    private SelenideElement emailInput = $("input[name='log_email']");
    private SelenideElement passwordInput = $("input[name='log_password']");
    private SelenideElement loginButton = $("input[name='login_button']");

    // Element de verificare după login (Homepage)
    private SelenideElement userDetails = $(".user_details");

    // --- Metode ---

    public void openLoginPage() {
        open("https://test.hapifyme.com/login_register.php");
    }

    public void fillCredentials(String email, String password) {
        // shouldBe(visible) apare în raport ca un pas de verificare "visible"
        emailInput.shouldBe(visible).setValue(email);
        passwordInput.setValue(password);
    }

    public void submitLogin() {
        // shouldBe(clickable) apare în raport ca verificare, apoi click-ul
        loginButton.shouldBe(enabled).click();
    }

    public void verifyLoginSuccess() {
        // Această verificare va fi logată în raport cu status PASSED
        userDetails.shouldBe(visible);
    }
}