package qa16.chapter4practice.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class LoginPage {

    // Selectori definiți direct
    private SelenideElement emailInput = $("input[name='log_email']");
    private SelenideElement passwordInput = $("input[name='log_password']");
    private SelenideElement loginButton = $("input[name='login_button']");

    // Selector pentru verificare succes (ex: apare feed-ul sau bara de navigare)
    private SelenideElement searchBar = $("#search_text_input"); // Sau un element specific paginii de home

    public void open() {
        // Folosim URL-ul din Singleton, dar adăugăm pagina specifică
        String url = qa16.chapter4practice.config.AppConfig.getInstance().getBaseUrl() + "/login_register.php";
        com.codeborne.selenide.Selenide.open(url);
    }

    public void login(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
        loginButton.click();
    }

    public boolean isLoggedIn() {
        // Verificăm dacă un element specific utilizatorului logat este vizibil
        // shouldBe(visible) ar arunca eroare, așa că folosim isDisplayed pentru boolean
        // Sau așteptăm explicit:
        searchBar.shouldBe(visible);
        return true;
    }
}


