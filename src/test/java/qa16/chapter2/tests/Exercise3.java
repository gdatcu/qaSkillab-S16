package qa16.chapter2.tests;

import org.testng.annotations.Test;
import static com.codeborne.selenide.Selenide.*;
import static org.assertj.core.api.Assertions.assertThat;

public class Exercise3 {

    @Test
    public void messageValidation() {
        // ... pașii de login ...
        open("https://test.hapifyme.com/login_register.php");

        // Folosim selectori CSS simpli bazați pe atributul 'name'
        $("input[name='log_email']").setValue("george.datcu@hotmail.com");
        $("input[name='log_password']").setValue("qazXSW@13");

        // Click pe butonul de login
        $("input[name='login_button']").click();

        open("https://test.hapifyme.com/messages.php");

        // Luăm prima conversație din listă (loaded_conversations)
        // Selectorul depinde de structura messages.php
        String lastPersonName = $$(".loaded_conversations .user_found_messages")
                .first()
                .text(); // Extrage tot textul din div

        // Curățăm textul dacă conține și timestamp (split, substring)
        // Pentru exercițiu, validăm string-ul brut

        System.out.println("Nume găsit: " + lastPersonName);

        assertThat(lastPersonName)
                .isNotNull()
                .isNotEmpty()
                .doesNotContainPattern("\\d"); // Verifică să nu aibă cifre (regex simplu)
    }
}