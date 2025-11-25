package qa16.chapter3.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    // 1. Definirea Elementelor (Lazy Loading)
    private SelenideElement emailInput = $("input[name='log_email']");
    private SelenideElement passwordInput = $("input[name='log_password']");
    private SelenideElement loginButton = $("input[name='login_button']");
    private SelenideElement registerLink = $(".signup"); // Link-ul "Register here"

    // 2. Metode de Acțiune
    public void openPage() {
        open("https://test.hapifyme.com/login_register.php");
    }

    // Navigare către pagina de Register (prin click pe link sau direct)
    public void goToRegister() {
        // Putem face click pe link dacă suntem deja pe pagină
        if (registerLink.isDisplayed()) {
            registerLink.click();
        } else {
            // Sau deschidem direct URL-ul
            openPage();
        }
    }

    // În clasa LoginPage
    public HomePage login(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
        loginButton.click();
        return new HomePage(); // Returnează următoarea pagină logică
    }
}


