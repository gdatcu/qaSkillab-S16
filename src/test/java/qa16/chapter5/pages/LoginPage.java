package qa16.chapter5.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class LoginPage {

    private SelenideElement emailInput = $("input[name='log_email']");
    private SelenideElement passwordInput = $("input[name='log_password']");
    private SelenideElement loginButton = $("input[name='login_button']");
    private SelenideElement errorMsg = $("#em_match"); // Exemplu de element de eroare

    public void openPage() {
        open("https://test.hapifyme.com/login_register.php");
    }

    public void login(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
        loginButton.click();
    }

    // Metodă pentru a verifica dacă suntem logați (căutăm elemente specifice home page)
    public void checkLoginSuccess() {
        $(".main_column").shouldBe(visible);
    }
}