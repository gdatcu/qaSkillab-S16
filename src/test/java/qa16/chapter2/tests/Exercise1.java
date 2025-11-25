package qa16.chapter2.tests;

import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class Exercise1 {
    @Test
    public void profileValidation() {
        // ... pașii de login ...

        open("https://test.hapifyme.com/login_register.php");

        // Folosim selectori CSS simpli bazați pe atributul 'name'
        $("input[name='log_email']").setValue("george.datcu@hotmail.com");
        $("input[name='log_password']").setValue("qazXSW@13");

        // Click pe butonul de login
        $("input[name='login_button']").click();

        // Notă: Selenide nu închide browserul imediat dacă testul eșuează,
        // dar îl închide automat la finalul thread-ului de testare.

        // Click pe link-ul către profil din meniul de navigare (nav bar)
        $("nav > a:first-child").click(); // Exemplu selector generic

        // Sau click pe poza/nume din stanga (main_column) dacă suntem pe index
        // $$(".user_details a").first().click();

        // Verificare
        // Dacă vrei să fii sigur că elementul este vizibil utilizatorului (nu doar ascuns în cod):
        $(".profile_info").shouldBe(visible);

        // Dacă vrei să verifici conținutul exact (de exemplu, numărul de postări)
        $(".profile_info").shouldHave(text("Posts: 33"));
    }
}
