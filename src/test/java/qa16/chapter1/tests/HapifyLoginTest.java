package qa16.chapter1.tests;


import org.testng.annotations.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class HapifyLoginTest {

    @Test
    public void loginTest() {
        open("https://test.hapifyme.com/login_register.php");

        // Folosim selectori CSS simpli bazați pe atributul 'name'
        $("input[name='log_email']").setValue("george.datcu@hotmail.com");
        $("input[name='log_password']").setValue("qazXSW@13");

        // Click pe butonul de login
        $("input[name='login_button']").click();

        // Notă: Selenide nu închide browserul imediat dacă testul eșuează,
        // dar îl închide automat la finalul thread-ului de testare.

// ... în interiorul metodei de test, după login ...

// $$ returnează o colecție. Putem verifica dimensiunea ei imediat.
        $$(".status_post").shouldHave(sizeGreaterThan(0));

// Putem itera sau extrage elemente
// Obține textul primei postări
        String firstPostText = $$(".status_post").first().text();

// Filtrare: Găsește toate postările care conțin textul "Hello"
        $$(".status_post").filterBy(text("Hello")).shouldHave(size(4));

    }
}
